package com.hemolink.bdfers.integration;

import com.hemolink.bdfers.dto.request.BloodRequestRequest;
import com.hemolink.bdfers.entity.AppUser;
import com.hemolink.bdfers.entity.BloodRequest;
import com.hemolink.bdfers.entity.DonorMatch;
import com.hemolink.bdfers.entity.DonorProfile;
import com.hemolink.bdfers.entity.Notification;
import com.hemolink.bdfers.enums.AvailabilityStatus;
import com.hemolink.bdfers.enums.BloodGroup;
import com.hemolink.bdfers.enums.MatchingStatus;
import com.hemolink.bdfers.enums.NotificationType;
import com.hemolink.bdfers.enums.RequestUrgency;
import com.hemolink.bdfers.repository.BloodRequestRepository;
import com.hemolink.bdfers.repository.DonationRecordRepository;
import com.hemolink.bdfers.repository.DonorMatchRepository;
import com.hemolink.bdfers.repository.DonorProfileRepository;
import com.hemolink.bdfers.repository.NotificationRepository;
import com.hemolink.bdfers.repository.UserRepository;
import com.hemolink.bdfers.service.BloodRequestService;
import com.hemolink.bdfers.service.DonorMatchingService;
import com.hemolink.bdfers.service.NotificationService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BloodRequestWorkflowIntegrationTest {

    private static final String REQUESTER_EMAIL = "requester@example.com";
    private static final Long REQUEST_ID = 101L;
    private static final Long DONOR_ID = 202L;

    @Mock private BloodRequestRepository bloodRequestRepository;
    @Mock private UserRepository userRepository;
    @Mock private DonorMatchRepository donorMatchRepository;
    @Mock private DonationRecordRepository donationRecordRepository;
    @Mock private DonorProfileRepository donorProfileRepository;
    @Mock private NotificationRepository notificationRepository;

    private BloodRequestService bloodRequestService;

    @BeforeEach
    void setUp() {
        NotificationService notificationService = new NotificationService(
                notificationRepository, userRepository, donorMatchRepository);

        DonorMatchingService donorMatchingService = new DonorMatchingService(
                bloodRequestRepository, donorProfileRepository,
                donorMatchRepository, notificationService);

        bloodRequestService = new BloodRequestService(
                bloodRequestRepository, userRepository, donorMatchingService,
                donorMatchRepository, donationRecordRepository,
                notificationService, Clock.systemUTC());
    }

    @Test
    void criticalRequestCreationShouldGenerateDonorMatchAndNotification() {
        AppUser requester = new AppUser();
        requester.setId(1L);
        requester.setEmail(REQUESTER_EMAIL);

        AppUser donorUser = new AppUser();
        donorUser.setId(2L);
        donorUser.setEmail("donor@example.com");

        DonorProfile donor = mock(DonorProfile.class);
        when(donor.getId()).thenReturn(DONOR_ID);
        when(donor.getUser()).thenReturn(donorUser);

        when(userRepository.findByEmail(REQUESTER_EMAIL))
                .thenReturn(Optional.of(requester));
        when(userRepository.findAllByRoleAndActiveTrue(any()))
                .thenReturn(List.of());

        when(bloodRequestRepository.saveAndFlush(any(BloodRequest.class)))
                .thenAnswer(invocation -> {
                    BloodRequest saved = invocation.getArgument(0);
                    saved.setId(REQUEST_ID);
                    bloodRequestRepositorySaveAndFlushResult = saved;
                    return saved;
                });
        when(bloodRequestRepository.findById(REQUEST_ID))
                .thenAnswer(invocation ->
                        Optional.ofNullable(bloodRequestRepositorySaveAndFlushResult));
        when(donorProfileRepository.findMatchCandidates(
                anySet(), anyString(), eq(AvailabilityStatus.AVAILABLE), eq(1L)))
                .thenReturn(List.of(donor));
        when(donorMatchRepository.findDonorIdsByRequestId(REQUEST_ID))
                .thenReturn(List.of());

        BloodRequestRequest request = new BloodRequestRequest();
        request.setBloodGroup(BloodGroup.A_POSITIVE);
        request.setUnitsRequired(2);
        request.setCity(" Sukkur ");
        request.setHospitalName(" City Hospital ");
        request.setRequiredAt(LocalDateTime.now().plusDays(1));
        request.setUrgency(RequestUrgency.CRITICAL);

        BloodRequest created = bloodRequestService.createRequest(
                request, REQUESTER_EMAIL);

        assertNotNull(created);
        assertEquals(REQUEST_ID, created.getId());
        assertEquals("Sukkur", created.getCity());
        assertEquals("City Hospital", created.getHospitalName());
        assertEquals(MatchingStatus.MATCHES_FOUND, created.getMatchingStatus());

        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<DonorMatch>> matchCaptor =
                ArgumentCaptor.forClass(List.class);
        verify(donorMatchRepository).saveAll(matchCaptor.capture());
        assertEquals(1, matchCaptor.getValue().size());
        assertSame(donor, matchCaptor.getValue().get(0).getDonor());
        assertSame(created, matchCaptor.getValue().get(0).getBloodRequest());

        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<Notification>> notificationCaptor =
                ArgumentCaptor.forClass(List.class);
        verify(notificationRepository, times(2))
                .saveAll(notificationCaptor.capture());

        List<List<Notification>> savedNotificationBatches =
                notificationCaptor.getAllValues();
        List<Notification> donorNotifications = savedNotificationBatches.stream()
                .filter(batch -> !batch.isEmpty())
                .findFirst()
                .orElseThrow();

        assertEquals(1, donorNotifications.size());
        assertSame(donorUser, donorNotifications.get(0).getUser());
        assertSame(created, donorNotifications.get(0).getBloodRequest());
        assertEquals(NotificationType.MATCH, donorNotifications.get(0).getType());

        verify(donorProfileRepository).findMatchCandidates(
                anySet(), eq("Sukkur"), eq(AvailabilityStatus.AVAILABLE), eq(1L));
        verify(bloodRequestRepository).save(created);
    }

    // Holds the request instance returned by the mocked save operation.
    private BloodRequest bloodRequestRepositorySaveAndFlushResult;
}
