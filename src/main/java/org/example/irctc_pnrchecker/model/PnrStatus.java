package org.example.irctc_pnrchecker.model;

/**
 * Represents the status details for a railway PNR enquiry.
 */
public record PnrStatus(
        String pnrNumber,
        String trainNumber,
        String trainName,
        String fromStation,
        String toStation,
        String journeyDate,
        String travelClass,
        String currentStatus,
        String coachAndBerth,
        boolean chartPrepared
) {
}
