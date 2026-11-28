
package com.hemolink.bdfers.service;

import com.hemolink.bdfers.dto.response.Advice;
import com.hemolink.bdfers.enums.AdviceLevel;
import com.hemolink.bdfers.enums.GuidanceKey;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class EligibilityAdvisorTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 11, 28);

    private EligibilityAdvisor advisor;
    private GuidanceSettings settings;

    @BeforeEach
    void setUp() {
        Clock fixedClock = Clock.fixed(
                Instant.parse("2026-11-28T00:00:00Z"),
                ZoneOffset.UTC
        );

        advisor = new EligibilityAdvisor(fixedClock);

        Map<GuidanceKey, BigDecimal> values =
                new EnumMap<>(GuidanceKey.class);

        values.put(GuidanceKey.MIN_AGE_YEARS, new BigDecimal("18"));
        values.put(GuidanceKey.MAX_AGE_YEARS, new BigDecimal("65"));
        values.put(GuidanceKey.MIN_WEIGHT_KG, new BigDecimal("50"));
        values.put(GuidanceKey.MIN_HAEMOGLOBIN_G_DL, new BigDecimal("12.5"));
        values.put(GuidanceKey.MAX_CBC_AGE_DAYS, new BigDecimal("90"));
        values.put(GuidanceKey.MIN_DAYS_BETWEEN_DONATIONS, new BigDecimal("90"));
        values.put(GuidanceKey.MAX_UNITS_PER_DONATION, new BigDecimal("2"));

        settings = new GuidanceSettings(values);
    }

    private EligibilityAdvisor.Input validInput() {
        return new EligibilityAdvisor.Input(
                TODAY.minusYears(25),
                TODAY.minusDays(120),
                new BigDecimal("65"),
                new BigDecimal("14.0"),
                TODAY.minusDays(30),
                1
        );
    }

    @Test
    void shouldReturnTodayFromInjectedClock() {
        assertEquals(TODAY, advisor.today());
    }

    @Test
    void shouldReturnOkForInputMeetingAllGuidanceThresholds() {
        Advice advice = advisor.assess(validInput(), settings);

        assertEquals(AdviceLevel.OK, advice.getLevel());
        assertTrue(advice.isOk());
        assertTrue(advice.getReasons().isEmpty());
    }

    @Test
    void shouldFlagAgeBelowMinimum() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(17),
                null,
                new BigDecimal("60"),
                new BigDecimal("14"),
                TODAY.minusDays(10),
                1
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertTrue(advice.getReasons().stream()
                .anyMatch(reason -> reason.contains("below the guidance minimum")));
    }

    @Test
    void shouldFlagAgeAboveMaximum() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(66),
                null,
                new BigDecimal("60"),
                new BigDecimal("14"),
                TODAY.minusDays(10),
                1
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertTrue(advice.getReasons().stream()
                .anyMatch(reason -> reason.contains("above the guidance maximum")));
    }

    @Test
    void shouldAcceptAgeExactlyAtMinimumAndMaximum() {
        EligibilityAdvisor.Input minimumAgeInput =
                new EligibilityAdvisor.Input(
                        TODAY.minusYears(18), null,
                        new BigDecimal("50"), new BigDecimal("12.5"),
                        TODAY.minusDays(90), 2
                );

        EligibilityAdvisor.Input maximumAgeInput =
                new EligibilityAdvisor.Input(
                        TODAY.minusYears(65), null,
                        new BigDecimal("50"), new BigDecimal("12.5"),
                        TODAY.minusDays(90), 2
                );

        assertEquals(AdviceLevel.OK,
                advisor.assess(minimumAgeInput, settings).getLevel());

        assertEquals(AdviceLevel.OK,
                advisor.assess(maximumAgeInput, settings).getLevel());
    }

    @Test
    void shouldFlagWeightBelowMinimum() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("49.9"), new BigDecimal("14"),
                TODAY.minusDays(10), 1
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertTrue(advice.getReasons().stream()
                .anyMatch(reason -> reason.contains("Weight")));
    }

    @Test
    void shouldAcceptWeightExactlyAtMinimum() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("50"), new BigDecimal("14"),
                TODAY.minusDays(10), 1
        );

        assertEquals(AdviceLevel.OK,
                advisor.assess(input, settings).getLevel());
    }

    @Test
    void shouldFlagLowHaemoglobin() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("60"), new BigDecimal("12.4"),
                TODAY.minusDays(10), 1
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertTrue(advice.getReasons().stream()
                .anyMatch(reason -> reason.contains("Haemoglobin")));
    }

    @Test
    void shouldAcceptHaemoglobinExactlyAtMinimum() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("60"), new BigDecimal("12.5"),
                TODAY.minusDays(10), 1
        );

        assertEquals(AdviceLevel.OK,
                advisor.assess(input, settings).getLevel());
    }

    @Test
    void shouldFlagCbcOlderThanConfiguredLimit() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("60"), new BigDecimal("14"),
                TODAY.minusDays(91), 1
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertTrue(advice.getReasons().stream()
                .anyMatch(reason -> reason.contains("CBC result is older")));
    }

    @Test
    void shouldAcceptCbcExactlyAtConfiguredLimit() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("60"), new BigDecimal("14"),
                TODAY.minusDays(90), 1
        );

        assertEquals(AdviceLevel.OK,
                advisor.assess(input, settings).getLevel());
    }

    @Test
    void shouldFlagDonationBeforeMinimumInterval() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), TODAY.minusDays(89),
                new BigDecimal("60"), new BigDecimal("14"),
                TODAY.minusDays(10), 1
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertTrue(advice.getReasons().stream()
                .anyMatch(reason -> reason.contains("sooner than the guidance interval")));
    }

    @Test
    void shouldAcceptDonationExactlyAtMinimumInterval() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), TODAY.minusDays(90),
                new BigDecimal("60"), new BigDecimal("14"),
                TODAY.minusDays(10), 1
        );

        assertEquals(AdviceLevel.OK,
                advisor.assess(input, settings).getLevel());
    }

    @Test
    void shouldFlagUnitsAboveConfiguredMaximum() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("60"), new BigDecimal("14"),
                TODAY.minusDays(10), 3
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertTrue(advice.getReasons().stream()
                .anyMatch(reason -> reason.contains("guidance maximum")));
    }

    @Test
    void shouldAcceptUnitsExactlyAtConfiguredMaximum() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(25), null,
                new BigDecimal("60"), new BigDecimal("14"),
                TODAY.minusDays(10), 2
        );

        assertEquals(AdviceLevel.OK,
                advisor.assess(input, settings).getLevel());
    }

    @Test
    void shouldSkipChecksWhenInputValuesAreNull() {
        EligibilityAdvisor.Input input =
                new EligibilityAdvisor.Input(null, null, null, null, null, null);

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.OK, advice.getLevel());
        assertTrue(advice.getReasons().isEmpty());
    }

    @Test
    void shouldSkipChecksWhenSettingsAreDisabled() {
        GuidanceSettings emptySettings =
                new GuidanceSettings(Map.of());

        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(17),
                TODAY.minusDays(10),
                new BigDecimal("30"),
                new BigDecimal("5"),
                TODAY.minusDays(500),
                5
        );

        Advice advice = advisor.assess(input, emptySettings);

        assertEquals(AdviceLevel.OK, advice.getLevel());
        assertTrue(advice.getReasons().isEmpty());
    }

    @Test
    void shouldReturnNotAdvisedWithoutBlockingTheAssessment() {
        EligibilityAdvisor.Input input = new EligibilityAdvisor.Input(
                TODAY.minusYears(17), null,
                new BigDecimal("40"), new BigDecimal("10"),
                TODAY.minusDays(10), 1
        );

        Advice advice = advisor.assess(input, settings);

        assertEquals(AdviceLevel.NOT_ADVISED, advice.getLevel());
        assertFalse(advice.isOk());

        // The advisor returns guidance; it does not throw or block the assessment.
        assertFalse(advice.getReasons().isEmpty());
    }

    @Test
    void shouldIncludeNeutralFactsInAdvice() {
        Advice advice = advisor.assess(validInput(), settings);

        assertFalse(advice.getFacts().isEmpty());
        assertTrue(advice.getFacts().stream()
                .anyMatch(fact -> fact.contains("offering 1 unit")));
        assertTrue(advice.getFacts().stream()
                .anyMatch(fact -> fact.contains("last donation")));
    }
}
