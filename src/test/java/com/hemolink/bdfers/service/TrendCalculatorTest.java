
package com.hemolink.bdfers.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.hemolink.bdfers.dto.response.TrendData;

class TrendCalculatorTest {

    @Test
    void shouldParseValidPeriods() {
        assertEquals(TrendCalculator.Period.WEEK,
                TrendCalculator.parsePeriod("WEEK"));
        assertEquals(TrendCalculator.Period.MONTH,
                TrendCalculator.parsePeriod("MONTH"));
        assertEquals(TrendCalculator.Period.YEAR,
                TrendCalculator.parsePeriod("YEAR"));
    }

    @Test
    void shouldParsePeriodIgnoringCaseAndWhitespace() {
        assertEquals(TrendCalculator.Period.WEEK,
                TrendCalculator.parsePeriod(" week "));
    }

    @Test
    void shouldDefaultToYearForNullOrInvalidPeriod() {
        assertEquals(TrendCalculator.Period.YEAR,
                TrendCalculator.parsePeriod(null));
        assertEquals(TrendCalculator.Period.YEAR,
                TrendCalculator.parsePeriod("INVALID"));
    }

    @Test
    void shouldCreateSevenDailyBucketsForWeek() {
        LocalDate today = LocalDate.of(2026, 11, 28);

        List<TrendCalculator.Bucket> buckets =
                TrendCalculator.buckets(TrendCalculator.Period.WEEK, 2026, today);

        assertEquals(7, buckets.size());
        assertEquals(LocalDate.of(2026, 11, 22).atStartOfDay(),
                buckets.get(0).start());
        assertEquals(LocalDate.of(2026, 11, 28).atStartOfDay(),
                buckets.get(6).start());
        assertEquals(LocalDate.of(2026, 11, 29).atStartOfDay(),
                buckets.get(6).end());
    }

    @Test
    void shouldCreateThirtyDailyBucketsForMonth() {
        LocalDate today = LocalDate.of(2026, 11, 28);

        List<TrendCalculator.Bucket> buckets =
                TrendCalculator.buckets(TrendCalculator.Period.MONTH, 2026, today);

        assertEquals(30, buckets.size());
        assertEquals(LocalDate.of(2026, 10, 30).atStartOfDay(),
                buckets.get(0).start());
        assertEquals(LocalDate.of(2026, 11, 28).atStartOfDay(),
                buckets.get(29).start());
    }

    @Test
    void shouldCreateTwelveMonthlyBucketsForYear() {
        List<TrendCalculator.Bucket> buckets =
                TrendCalculator.buckets(
                        TrendCalculator.Period.YEAR,
                        2026,
                        LocalDate.of(2026, 11, 28));

        assertEquals(12, buckets.size());
        assertEquals("Jan", buckets.get(0).label());
        assertEquals("Dec", buckets.get(11).label());
        assertEquals(LocalDate.of(2026, 1, 1).atStartOfDay(),
                buckets.get(0).start());
        assertEquals(LocalDate.of(2027, 1, 1).atStartOfDay(),
                buckets.get(11).end());
    }

    @Test
    void shouldCountTimestampsInCorrectDailyBuckets() {
        LocalDate today = LocalDate.of(2026, 11, 28);

        List<TrendCalculator.Bucket> buckets =
                TrendCalculator.buckets(TrendCalculator.Period.WEEK, 2026, today);

        List<LocalDateTime> timestamps = List.of(
                LocalDateTime.of(2026, 11, 22, 10, 0),
                LocalDateTime.of(2026, 11, 22, 15, 0),
                LocalDateTime.of(2026, 11, 25, 12, 0),
                LocalDateTime.of(2026, 11, 28, 9, 0)
        );

        List<Long> counts = TrendCalculator.count(buckets, timestamps);

        assertEquals(List.of(2L, 0L, 0L, 1L, 0L, 0L, 1L), counts);
    }

    @Test
    void shouldIgnoreNullAndOutOfRangeTimestamps() {
        LocalDate today = LocalDate.of(2026, 11, 28);

        List<TrendCalculator.Bucket> buckets =
                TrendCalculator.buckets(TrendCalculator.Period.WEEK, 2026, today);

        List<LocalDateTime> timestamps = java.util.Arrays.asList(
                null,
                LocalDateTime.of(2026, 11, 21, 23, 59),
                LocalDateTime.of(2026, 11, 29, 0, 0),
                LocalDateTime.of(2026, 11, 24, 10, 0)
        );

        assertEquals(List.of(0L, 0L, 1L, 0L, 0L, 0L, 0L),
                TrendCalculator.count(buckets, timestamps));
    }

    @Test
    void shouldCountTimestampAtBucketStartButNotAtBucketEnd() {
        LocalDate today = LocalDate.of(2026, 11, 28);

        List<TrendCalculator.Bucket> buckets =
                TrendCalculator.buckets(TrendCalculator.Period.WEEK, 2026, today);

        List<LocalDateTime> timestamps = List.of(
                LocalDateTime.of(2026, 11, 22, 0, 0),
                LocalDateTime.of(2026, 11, 23, 0, 0)
        );

        List<Long> counts = TrendCalculator.count(buckets, timestamps);

        assertEquals(1L, counts.get(0));
        assertEquals(1L, counts.get(1));
    }

    @Test
    void shouldBuildTrendDataWithCorrectLabelsAndCounts() {
        LocalDate today = LocalDate.of(2026, 11, 28);

        List<TrendCalculator.Bucket> buckets =
                TrendCalculator.buckets(TrendCalculator.Period.WEEK, 2026, today);

        TrendData data = TrendCalculator.build(
                TrendCalculator.Period.WEEK,
                2026,
                buckets,
                List.of(LocalDateTime.of(2026, 11, 22, 10, 0)),
                List.of(
                        LocalDateTime.of(2026, 11, 22, 12, 0),
                        LocalDateTime.of(2026, 11, 25, 14, 0)
                )
        );

        assertEquals("WEEK", data.getPeriod());
        assertEquals(2026, data.getYear());
        assertEquals(7, data.getLabels().size());
        assertEquals(1L, data.getRequests().get(0));
        assertEquals(1L, data.getMatches().get(0));
        assertEquals(1L, data.getMatches().get(3));
    }
}
