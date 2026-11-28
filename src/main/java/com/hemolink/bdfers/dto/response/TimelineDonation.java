package com.hemolink.bdfers.dto.response;

import java.time.LocalDate;

/** A single reported donation nested under a request's Donations timeline stage. */
public class TimelineDonation {
    private final String outcome;
    private final int units;
    private final LocalDate date;

    public TimelineDonation(String outcome, int units, LocalDate date) {
        this.outcome = outcome;
        this.units = units;
        this.date = date;
    }

    public String getOutcome() { return outcome; }
    public int getUnits() { return units; }
    public LocalDate getDate() { return date; }
}
