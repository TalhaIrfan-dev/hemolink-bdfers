package com.hemolink.bdfers.integration;

import com.hemolink.bdfers.dto.request.HealthCheckRequest;
import com.hemolink.bdfers.entity.*;
import com.hemolink.bdfers.enums.*;
import com.hemolink.bdfers.exception.BusinessRuleException;
import com.hemolink.bdfers.repository.*;
import com.hemolink.bdfers.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** CI-02: real settings, advice, acceptance and notification logic. */
@ExtendWith(MockitoExtension.class)
class DonorAcceptanceIntegrationTest {
    @Mock DonorMatchRepository matches;
    @Mock DonorHealthCheckRepository checks;
    @Mock DonorProfileRepository donors;
    @Mock DonationGuidanceSettingRepository settings;
    @Mock GuidanceSettingAuditRepository audit;
    @Mock UserRepository users;
    @Mock NotificationRepository notifications;
    @Captor ArgumentCaptor<DonorHealthCheck> savedCheck;
    @Captor ArgumentCaptor<Iterable<Notification>> savedNotifications;

    private static final LocalDate TODAY = LocalDate.of(2026, 11, 28);
    private static final String EMAIL = "donor@example.test";
    private DonorAcceptanceService service;
    private DonorMatch match;
    private DonorProfile donor;
    private AppUser requester;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(TODAY.atStartOfDay().toInstant(ZoneOffset.UTC), ZoneOffset.UTC);
        service = new DonorAcceptanceService(matches, checks, donors,
                new NotificationService(notifications, users, matches),
                new GuidanceSettingsService(settings, audit, users, clock), new EligibilityAdvisor(clock));
        requester = new AppUser(); requester.setId(100L);
        BloodRequest request = new BloodRequest();
        request.setId(1L);
        request.setRequester(requester);
        request.setUrgency(RequestUrgency.CRITICAL);
        request.setAdminStatus(RequestAdminStatus.PENDING);
        request.setUnitsRequired(2); request.setFulfilledUnits(0);
        donor = new DonorProfile();
        donor.setActive(true);
        donor.setDateOfBirth(TODAY.minusYears(25));
        donor.setWeight(new BigDecimal("60"));
        match = new DonorMatch();
        match.setBloodRequest(request); match.setDonor(donor);
        match.setDonorResponse(DonorResponse.PENDING);
        when(matches.findByIdAndDonorUserEmail(10L, EMAIL)).thenReturn(Optional.of(match));
        when(checks.findByMatch_Id(10L)).thenReturn(Optional.empty());
        // Synthetic software settings, not medical advice. Unlisted checks are disabled.
        when(settings.findAll()).thenReturn(List.of(
                setting(GuidanceKey.MIN_HAEMOGLOBIN_G_DL, "12.5"),
                setting(GuidanceKey.MIN_WEIGHT_KG, "50"),
                setting(GuidanceKey.MIN_AGE_YEARS, "18"),
                setting(GuidanceKey.MAX_AGE_YEARS, "65")));
    }

    private DonationGuidanceSetting setting(GuidanceKey key, String value) {
        DonationGuidanceSetting row = new DonationGuidanceSetting(key.name());
        row.setSettingValue(new BigDecimal(value));
        return row;
    }

    private HealthCheckRequest form(String hb, boolean acknowledged) {
        HealthCheckRequest form = new HealthCheckRequest();
        form.setHaemoglobinGdl(new BigDecimal(hb));
        form.setWeightKg(new BigDecimal("65"));
        form.setCbcDate(TODAY.minusDays(5));
        form.setUnitsOffered(1);
        form.setAcknowledged(acknowledged);
        return form;
    }

    private void assertAccepted(AdviceLevel level, boolean againstAdvice) {
        assertEquals(DonorResponse.ACCEPTED, match.getDonorResponse());
        assertFalse(match.isDonorConsent(), "Acceptance is not contact consent");
        assertNull(match.getConsentAt());
        verify(checks).save(savedCheck.capture());
        assertSame(match, savedCheck.getValue().getMatch());
        assertEquals(level, savedCheck.getValue().getAdvice());
        assertEquals(againstAdvice, savedCheck.getValue().isAcceptedAgainstAdvice());
        assertEquals(new BigDecimal("65"), donor.getWeight());
        verify(donors).save(donor);
        verify(matches).save(match);
        verify(notifications).saveAll(savedNotifications.capture());
        var iterator = savedNotifications.getValue().iterator();
        Notification note = iterator.next();
        assertFalse(iterator.hasNext());
        assertSame(requester, note.getUser());
        assertEquals(NotificationType.RESPONSE, note.getType());
        assertTrue(note.getMessage().contains("contact details stay hidden"));
        assertFalse(note.getMessage().contains("Haemoglobin"));
    }

    @Test
    void looksOkAllowsAcceptanceWithoutAcknowledgement() {
        assertEquals(AdviceLevel.OK, service.accept(10L, EMAIL, form("14.0", false)).getLevel());
        assertAccepted(AdviceLevel.OK, false);
    }

    @Test
    void notAdvisedAllowsAcceptanceAfterAcknowledgement() {
        assertEquals(AdviceLevel.NOT_ADVISED, service.accept(10L, EMAIL, form("12.4", true)).getLevel());
        assertAccepted(AdviceLevel.NOT_ADVISED, true);
    }

    @Test
    void notAdvisedWithoutAcknowledgementRejectsAcceptance() {
        BusinessRuleException ex = assertThrows(BusinessRuleException.class,
                () -> service.accept(10L, EMAIL, form("12.4", false)));
        assertTrue(ex.getMessage().contains("confirm that you understand"));
        assertEquals(DonorResponse.PENDING, match.getDonorResponse());
        verify(checks, never()).save(any());
        verify(matches, never()).save(any());
        verifyNoInteractions(donors, notifications);
    }
}
