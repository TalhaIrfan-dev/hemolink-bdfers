package com.hemolink.bdfers.integration;

import com.hemolink.bdfers.dto.request.BloodRequestRequest;
import com.hemolink.bdfers.entity.*;
import com.hemolink.bdfers.enums.*;
import com.hemolink.bdfers.repository.*;
import com.hemolink.bdfers.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Captor;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/** CI-01: real request, matching and notification services; mocked repositories. */
@ExtendWith(MockitoExtension.class)
class RequestMatchingIntegrationTest {
    @Mock BloodRequestRepository requests;
    @Mock UserRepository users;
    @Mock DonorProfileRepository donors;
    @Mock DonorMatchRepository matches;
    @Mock DonationRecordRepository donations;
    @Mock NotificationRepository notifications;
    @Captor ArgumentCaptor<Iterable<DonorMatch>> matchBatch;
    @Captor ArgumentCaptor<Iterable<Notification>> notificationBatch;

    private BloodRequestService service;
    private AppUser requester, donorUser, admin;
    private final AtomicReference<BloodRequest> stored = new AtomicReference<>();

    @BeforeEach
    void setUp() {
        requester = new AppUser(); requester.setId(100L);
        donorUser = new AppUser(); donorUser.setId(200L);
        admin = new AppUser(); admin.setId(300L);
        NotificationService notificationService = new NotificationService(notifications, users, matches);
        DonorMatchingService matchingService = new DonorMatchingService(requests, donors, matches, notificationService);
        service = new BloodRequestService(requests, users, matchingService, matches, donations,
                notificationService, Clock.system(ZoneOffset.UTC));
        when(users.findByEmail("requester@example.test")).thenReturn(Optional.of(requester));
        when(users.findAllByRoleAndActiveTrue(UserRole.ADMIN)).thenReturn(List.of(admin));
        when(requests.saveAndFlush(any(BloodRequest.class))).thenAnswer(invocation -> {
            BloodRequest request = invocation.getArgument(0);
            request.setId(1L); // simulate the ID assigned by persistence
            stored.set(request);
            return request;
        });
    }

    private BloodRequestRequest form(RequestUrgency urgency) {
        BloodRequestRequest form = new BloodRequestRequest();
        form.setBloodGroup(BloodGroup.A_POSITIVE);
        form.setUnitsRequired(2);
        form.setCity("Sukkur");
        form.setHospitalName("Test Hospital");
        form.setRequiredAt(LocalDateTime.now().plusDays(1));
        form.setUrgency(urgency);
        return form;
    }

    @Test
    void criticalSubmissionCreatesMatchAndNotifiesCorrectDonor() {
        DonorProfile donor = spy(new DonorProfile());
        doReturn(10L).when(donor).getId();
        donor.setUser(donorUser);
        donor.setBloodGroup(BloodGroup.O_POSITIVE);
        donor.setCity("Sukkur");
        donor.setAvailability(AvailabilityStatus.AVAILABLE);
        Set<BloodGroup> groups = Set.of(BloodGroup.A_POSITIVE, BloodGroup.A_NEGATIVE,
                BloodGroup.O_POSITIVE, BloodGroup.O_NEGATIVE);
        when(requests.findById(1L)).thenAnswer(inv -> Optional.ofNullable(stored.get()));
        when(donors.findMatchCandidates(groups, "Sukkur", AvailabilityStatus.AVAILABLE, 100L))
                .thenReturn(List.of(donor));
        when(matches.findDonorIdsByRequestId(1L)).thenReturn(List.of());

        BloodRequest result = service.createRequest(form(RequestUrgency.CRITICAL), "requester@example.test");

        assertEquals(RequestAdminStatus.PENDING, result.getAdminStatus());
        assertEquals(MatchingStatus.MATCHES_FOUND, result.getMatchingStatus());
        verify(donors).findMatchCandidates(groups, "Sukkur", AvailabilityStatus.AVAILABLE, 100L);
        verify(matches).saveAll(matchBatch.capture());
        var iterator = matchBatch.getValue().iterator();
        DonorMatch match = iterator.next();
        assertFalse(iterator.hasNext());
        assertSame(result, match.getBloodRequest());
        assertSame(donor, match.getDonor());
        assertEquals(DonorResponse.PENDING, match.getDonorResponse());
        assertFalse(match.isDonorConsent());
        verify(notifications, times(2)).saveAll(notificationBatch.capture());
        List<Notification> sent = new java.util.ArrayList<>();
        notificationBatch.getAllValues().forEach(batch -> batch.forEach(sent::add));
        assertEquals(2, sent.size());
        assertTrue(sent.stream().anyMatch(n -> n.getType() == NotificationType.ADMIN_QUEUE && n.getUser() == admin));
        assertTrue(sent.stream().anyMatch(n -> n.getType() == NotificationType.MATCH
                && n.getUser() == donorUser && n.getBloodRequest() == result && n.getMessage().contains("REQ-0001")));
        verify(requests).save(result);
    }

    @Test
    void normalSubmissionWaitsForApprovalAndOnlyNotifiesAdmin() {
        BloodRequest result = service.createRequest(form(RequestUrgency.NORMAL), "requester@example.test");
        assertEquals(RequestAdminStatus.PENDING, result.getAdminStatus());
        assertEquals(MatchingStatus.NOT_STARTED, result.getMatchingStatus());
        verifyNoInteractions(donors, matches);
        verify(requests, never()).findById(anyLong());
        verify(notifications).saveAll(notificationBatch.capture());
        var iterator = notificationBatch.getValue().iterator();
        Notification note = iterator.next();
        assertFalse(iterator.hasNext());
        assertSame(admin, note.getUser());
        assertEquals(NotificationType.ADMIN_QUEUE, note.getType());
        assertTrue(note.getMessage().contains("awaiting your approval"));
    }
}
