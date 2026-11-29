package com.hemolink.bdfers.integration;

import com.hemolink.bdfers.entity.*;
import com.hemolink.bdfers.enums.*;
import com.hemolink.bdfers.repository.*;
import com.hemolink.bdfers.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NormalRequestApprovalWorkflowIntegrationTest {
    private static final Long REQUEST_ID = 202L;
    private static final String ADMIN_EMAIL = "admin@hemolink.test";

    @Mock private BloodRequestRepository requestRepository;
    @Mock private DonorProfileRepository donorProfileRepository;
    @Mock private DonorMatchRepository donorMatchRepository;
    @Mock private DonationRecordRepository donationRecordRepository;
    @Mock private DonorHealthCheckRepository healthCheckRepository;
    @Mock private UserRepository userRepository;
    @Mock private NotificationService notificationService;

    private AdminService adminService;
    private BloodRequest request;
    private AppUser admin;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(Instant.parse("2026-11-29T08:00:00Z"), ZoneOffset.UTC);
        DonorMatchingService matchingService = new DonorMatchingService(
                requestRepository, donorProfileRepository, donorMatchRepository, notificationService);
        adminService = new AdminService(
                donorProfileRepository, donorMatchRepository, requestRepository,
                healthCheckRepository, donationRecordRepository, userRepository,
                matchingService, notificationService, clock);

        AppUser requester = new AppUser();
        requester.setId(100L);
        admin = new AppUser();
        admin.setId(900L);

        request = new BloodRequest();
        request.setId(REQUEST_ID);
        request.setRequester(requester);
        request.setBloodGroup(BloodGroup.A_POSITIVE);
        request.setUnitsRequired(2);
        request.setFulfilledUnits(0);
        request.setCity("Sukkur");
        request.setHospitalName("Civil Hospital");
        request.setUrgency(RequestUrgency.NORMAL);
        request.setAdminStatus(RequestAdminStatus.PENDING);
        request.setMatchingStatus(MatchingStatus.NOT_STARTED);

        when(requestRepository.findById(REQUEST_ID)).thenReturn(Optional.of(request));
        when(userRepository.findByEmail(ADMIN_EMAIL)).thenReturn(Optional.of(admin));
        lenient().when(notificationService.build(
                any(AppUser.class), any(BloodRequest.class), any(NotificationType.class), isNull()))
                .thenAnswer(invocation -> new Notification());
    }

    @Test
    void approvingNormalRequestShouldStartMatchingAndNotifyMatchedDonor() {
        DonorProfile donor = new DonorProfile();
        donor.setUser(new AppUser());
        donor.setBloodGroup(BloodGroup.O_POSITIVE);
        donor.setCity("Sukkur");
        donor.setAvailability(AvailabilityStatus.AVAILABLE);
        DonorProfile donorWithId = spy(donor);
        doReturn(501L).when(donorWithId).getId();

        when(donorProfileRepository.findMatchCandidates(
                anySet(), eq("Sukkur"), eq(AvailabilityStatus.AVAILABLE), eq(100L)))
                .thenReturn(List.of(donorWithId));
        when(donorMatchRepository.findDonorIdsByRequestId(REQUEST_ID)).thenReturn(List.of());

        adminService.reviewBloodRequest(
                REQUEST_ID, RequestAdminStatus.APPROVED, null, ADMIN_EMAIL);

        assertEquals(RequestAdminStatus.APPROVED, request.getAdminStatus());
        assertEquals(MatchingStatus.MATCHES_FOUND, request.getMatchingStatus());
        assertEquals(admin, request.getReviewedBy());
        assertNotNull(request.getReviewedAt());

        ArgumentCaptor<List<DonorMatch>> captor = ArgumentCaptor.forClass(List.class);
        verify(donorMatchRepository).saveAll(captor.capture());
        assertEquals(1, captor.getValue().size());
        DonorMatch match = captor.getValue().get(0);
        assertSame(request, match.getBloodRequest());
        assertSame(donorWithId, match.getDonor());
        assertEquals(DonorResponse.PENDING, match.getDonorResponse());
        assertFalse(match.isDonorConsent());

        verify(notificationService).requestReviewed(request, true, null);
        verify(notificationService).saveAll(argThat(notes -> notes.size() == 1));
        verify(requestRepository, atLeast(2)).save(request);
    }

    @Test
    void rejectingNormalRequestShouldNotStartDonorMatching() {
        String reason = "Request details could not be verified";
        adminService.reviewBloodRequest(
                REQUEST_ID, RequestAdminStatus.REJECTED, reason, ADMIN_EMAIL);

        assertEquals(RequestAdminStatus.REJECTED, request.getAdminStatus());
        assertEquals(reason, request.getRejectionReason());
        assertEquals(MatchingStatus.NOT_STARTED, request.getMatchingStatus());
        assertEquals(admin, request.getReviewedBy());
        assertNotNull(request.getReviewedAt());

        verify(requestRepository).save(request);
        verify(notificationService).requestReviewed(request, false, reason);
        verify(notificationService).requestEndedForDonors(
                request, "was rejected by an administrator.", null);
        verifyNoInteractions(donorProfileRepository);
        verify(donorMatchRepository, never()).saveAll(anyList());
    }
}
