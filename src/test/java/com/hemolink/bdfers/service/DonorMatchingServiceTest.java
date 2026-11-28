
package com.hemolink.bdfers.service;

import com.hemolink.bdfers.entity.AppUser;
import com.hemolink.bdfers.entity.BloodRequest;
import com.hemolink.bdfers.entity.DonorMatch;
import com.hemolink.bdfers.entity.DonorProfile;
import com.hemolink.bdfers.enums.AvailabilityStatus;
import com.hemolink.bdfers.enums.BloodGroup;
import com.hemolink.bdfers.enums.DonorResponse;
import com.hemolink.bdfers.enums.MatchingStatus;
import com.hemolink.bdfers.enums.RequestAdminStatus;
import com.hemolink.bdfers.enums.RequestUrgency;
import com.hemolink.bdfers.exception.BusinessRuleException;
import com.hemolink.bdfers.exception.NotFoundException;
import com.hemolink.bdfers.repository.BloodRequestRepository;
import com.hemolink.bdfers.repository.DonorMatchRepository;
import com.hemolink.bdfers.repository.DonorProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.hemolink.bdfers.entity.Notification;
import com.hemolink.bdfers.enums.NotificationType;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DonorMatchingServiceTest {

    @Mock
    private BloodRequestRepository requestRepository;

    @Mock
    private DonorProfileRepository donorProfileRepository;

    @Mock
    private DonorMatchRepository donorMatchRepository;

    @Mock
    private NotificationService notificationService;

    private DonorMatchingService service;

    private BloodRequest request;
    private AppUser requester;

    @BeforeEach
    void setUp() {
        service = new DonorMatchingService(
                requestRepository,
                donorProfileRepository,
                donorMatchRepository,
                notificationService
        );

        requester = new AppUser();
        requester.setId(100L);

        request = new BloodRequest();
        request.setId(1L);
        request.setRequester(requester);
        request.setBloodGroup(BloodGroup.A_POSITIVE);
        request.setCity("Sukkur");
        request.setUrgency(RequestUrgency.CRITICAL);
        request.setAdminStatus(RequestAdminStatus.PENDING);
        request.setMatchingStatus(MatchingStatus.NOT_STARTED);

        lenient().when(notificationService.build(
                any(AppUser.class),
                any(BloodRequest.class),
                any(NotificationType.class),
                isNull()
        )).thenAnswer(invocation -> new Notification());
    }

    @Test
    void generateMatchesShouldCreateMatchesForCriticalPendingRequest() {
        DonorProfile donor = createDonor(10L);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));
        when(donorProfileRepository.findMatchCandidates(
                anySet(),
                eq("Sukkur"),
                eq(AvailabilityStatus.AVAILABLE),
                eq(100L)))
                .thenReturn(List.of(donor));
        when(donorMatchRepository.findDonorIdsByRequestId(1L))
                .thenReturn(List.of());

        service.generateMatches(1L);

        ArgumentCaptor<List<DonorMatch>> captor =
                ArgumentCaptor.forClass(List.class);

        verify(donorMatchRepository).saveAll(captor.capture());

        assertEquals(1, captor.getValue().size());
        assertSame(request, captor.getValue().get(0).getBloodRequest());
        assertSame(donor, captor.getValue().get(0).getDonor());
        assertEquals(
                DonorResponse.PENDING,
                captor.getValue().get(0).getDonorResponse()
        );
        assertFalse(captor.getValue().get(0).isDonorConsent());

        assertEquals(MatchingStatus.MATCHES_FOUND, request.getMatchingStatus());
        verify(notificationService).saveAll(anyList());
        verify(requestRepository).save(request);
    }

    @Test
    void generateMatchesShouldRejectNormalPendingRequest() {
        request.setUrgency(RequestUrgency.NORMAL);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        assertThrows(
                BusinessRuleException.class,
                () -> service.generateMatches(1L)
        );

        verifyNoInteractions(donorProfileRepository);
        verify(donorMatchRepository, never()).saveAll(anyList());
        verify(notificationService, never()).saveAll(anyList());
    }

    @Test
    void generateMatchesShouldAllowNormalApprovedRequest() {
        request.setUrgency(RequestUrgency.NORMAL);
        request.setAdminStatus(RequestAdminStatus.APPROVED);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));
        when(donorProfileRepository.findMatchCandidates(
                anySet(), eq("Sukkur"),
                eq(AvailabilityStatus.AVAILABLE), eq(100L)))
                .thenReturn(List.of());
        when(donorMatchRepository.findDonorIdsByRequestId(1L))
                .thenReturn(List.of());

        service.generateMatches(1L);

        assertEquals(MatchingStatus.NO_MATCHES, request.getMatchingStatus());
        verify(donorMatchRepository).saveAll(anyList());
        verify(notificationService).saveAll(anyList());
        verify(requestRepository).save(request);
    }

    @Test
    void generateMatchesShouldRejectInactiveRequest() {
        request.setAdminStatus(RequestAdminStatus.REJECTED);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        assertThrows(
                BusinessRuleException.class,
                () -> service.generateMatches(1L)
        );

        verifyNoInteractions(donorProfileRepository);
        verify(donorMatchRepository, never()).saveAll(anyList());
    }

    @Test
    void generateMatchesShouldThrowWhenRequestDoesNotExist() {
        when(requestRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                NotFoundException.class,
                () -> service.generateMatches(1L)
        );

        verifyNoInteractions(donorProfileRepository);
        verifyNoInteractions(donorMatchRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void generateMatchesShouldNotCreateDuplicateMatches() {
        DonorProfile existingDonor = createDonor(10L);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));
        when(donorProfileRepository.findMatchCandidates(
                anySet(), eq("Sukkur"),
                eq(AvailabilityStatus.AVAILABLE), eq(100L)))
                .thenReturn(List.of(existingDonor));
        when(donorMatchRepository.findDonorIdsByRequestId(1L))
                .thenReturn(List.of(10L));

        service.generateMatches(1L);

        ArgumentCaptor<List<DonorMatch>> captor =
                ArgumentCaptor.forClass(List.class);

        verify(donorMatchRepository).saveAll(captor.capture());

        assertTrue(captor.getValue().isEmpty());
        assertEquals(MatchingStatus.MATCHES_FOUND, request.getMatchingStatus());

        verify(notificationService).saveAll(argThat(List::isEmpty));
    }

    @Test
    void generateMatchesShouldSetNoMatchesWhenNoDonorsFound() {
        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));
        when(donorProfileRepository.findMatchCandidates(
                anySet(), eq("Sukkur"),
                eq(AvailabilityStatus.AVAILABLE), eq(100L)))
                .thenReturn(List.of());
        when(donorMatchRepository.findDonorIdsByRequestId(1L))
                .thenReturn(List.of());

        service.generateMatches(1L);

        assertEquals(MatchingStatus.NO_MATCHES, request.getMatchingStatus());
        verify(donorMatchRepository).saveAll(anyList());
        verify(notificationService).saveAll(anyList());
        verify(requestRepository).save(request);
    }

    @Test
    void generateMatchesShouldNotCreateDuplicateForRepeatedCandidate() {
        DonorProfile donor = createDonor(10L);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));
        when(donorProfileRepository.findMatchCandidates(
                anySet(), eq("Sukkur"),
                eq(AvailabilityStatus.AVAILABLE), eq(100L)))
                .thenReturn(List.of(donor, donor));
        when(donorMatchRepository.findDonorIdsByRequestId(1L))
                .thenReturn(List.of());

        service.generateMatches(1L);

        ArgumentCaptor<List<DonorMatch>> captor =
                ArgumentCaptor.forClass(List.class);

        verify(donorMatchRepository).saveAll(captor.capture());

        assertEquals(1, captor.getValue().size());
        verify(notificationService).saveAll(argThat(list -> list.size() == 1));
    }

    private DonorProfile createDonor(Long donorId) {
        DonorProfile donor = new DonorProfile();
        donor.setUser(new AppUser());
        donor.setBloodGroup(BloodGroup.O_POSITIVE);
        donor.setCity("Sukkur");
        donor.setAvailability(AvailabilityStatus.AVAILABLE);
        return mockDonorWithId(donor, donorId);
    }

    private DonorProfile mockDonorWithId(
            DonorProfile donor, Long donorId) {
        DonorProfile profile = spy(donor);
        doReturn(donorId).when(profile).getId();
        return profile;
    }
}
