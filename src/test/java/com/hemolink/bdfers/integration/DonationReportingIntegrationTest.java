package com.hemolink.bdfers.integration;

import com.hemolink.bdfers.entity.*;
import com.hemolink.bdfers.enums.*;
import com.hemolink.bdfers.repository.*;
import com.hemolink.bdfers.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** CI-04: real donation, status-policy and notification logic. */
@ExtendWith(MockitoExtension.class)
class DonationReportingIntegrationTest {
    @Mock DonorMatchRepository matches;
    @Mock DonationRecordRepository donations;
    @Mock BloodRequestRepository requests;
    @Mock DonorProfileRepository donors;
    @Mock NotificationRepository notifications;
    @Mock UserRepository users;
    @Captor ArgumentCaptor<DonationRecord> record;
    @Captor ArgumentCaptor<Notification> note;

    private DonationReportingService service;
    private BloodRequest request;
    private DonorProfile donor;
    private DonorMatch match;
    private AppUser requester;
    private static final String EMAIL = "donor@example.test";
    private static final LocalDate DATE = LocalDate.now().minusDays(1);

    @BeforeEach
    void setUp() {
        service = new DonationReportingService(matches, donations, requests, donors,
                new NotificationService(notifications, users, matches));
        requester = new AppUser(); requester.setId(100L);
        request = new BloodRequest(); request.setId(1L);
        request.setRequester(requester);
        request.setBloodGroup(BloodGroup.A_POSITIVE); request.setCity("Sukkur");
        request.setAdminStatus(RequestAdminStatus.PENDING);
        request.setUrgency(RequestUrgency.CRITICAL);
        request.setUnitsRequired(2); request.setFulfilledUnits(0);
        donor = new DonorProfile(); donor.setActive(true);
        match = new DonorMatch(); match.setDonor(donor);
        match.setBloodRequest(request); match.setDonorResponse(DonorResponse.ACCEPTED);
        when(matches.findByIdAndDonorUserEmail(10L, EMAIL)).thenReturn(Optional.of(match));
        when(requests.findByIdForUpdate(1L)).thenReturn(Optional.of(request));
        when(donations.existsByMatch_Id(10L)).thenReturn(false);
    }

    private void report(int units) {
        service.reportOutcome(10L, EMAIL, DonationOutcome.COMPLETED, units, DATE);
    }

    private void assertSaved(int units) {
        verify(donations).save(record.capture());
        assertSame(match, record.getValue().getMatch());
        assertEquals(DonationOutcome.COMPLETED, record.getValue().getOutcome());
        assertEquals(units, record.getValue().getUnitsDonated());
        assertEquals(DATE, record.getValue().getDonationDate());
        assertEquals(DATE, donor.getLastDonationDate());
        verify(donors).save(donor);
        verify(requests).save(request);
        verify(notifications).save(note.capture());
        assertSame(requester, note.getValue().getUser());
        assertEquals(NotificationType.DONATION, note.getValue().getType());
    }

    @Test
    void partialDonationKeepsCriticalRequestPending() {
        report(1);
        assertEquals(1, request.getFulfilledUnits());
        assertEquals(RequestAdminStatus.PENDING, request.getAdminStatus());
        assertSaved(1);
        assertTrue(note.getValue().getMessage().contains("completed donation"));
        verify(matches, never()).findMatchesWithDonorDetails(anyLong());
    }

    @Test
    void finalDonationFulfilsCriticalPendingRequest() {
        request.setFulfilledUnits(1); // prior contribution simulated
        when(matches.findMatchesWithDonorDetails(1L)).thenReturn(List.of());
        report(1);
        assertEquals(2, request.getFulfilledUnits());
        assertEquals(RequestAdminStatus.FULFILLED, request.getAdminStatus());
        assertSaved(1);
        assertTrue(note.getValue().getMessage().contains("has been fulfilled"));
        verify(matches).findMatchesWithDonorDetails(1L);
    }

    @Test
    void excessiveUnitsAreRejectedBeforeUpdates() {
        request.setFulfilledUnits(1);
        assertThrows(IllegalArgumentException.class, () -> report(2));
        assertEquals(1, request.getFulfilledUnits());
        assertEquals(RequestAdminStatus.PENDING, request.getAdminStatus());
        assertNull(donor.getLastDonationDate());
        verify(donations, never()).save(any());
        verify(requests, never()).save(any());
        verifyNoInteractions(donors, notifications);
    }
}
