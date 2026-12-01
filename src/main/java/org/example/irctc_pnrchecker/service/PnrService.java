package org.example.irctc_pnrchecker.service;

import org.example.irctc_pnrchecker.model.PnrStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service providing in-memory PNR status lookups for demonstration.
 */
@Service
public class PnrService {

    private static final Map<String, PnrStatus> MOCK_PNRS = Map.of(
            "1234567890", new PnrStatus(
                    "1234567890",
                    "12951",
                    "Mumbai Rajdhani Express",
                    "MMCT (Mumbai Central)",
                    "NDLS (New Delhi)",
                    "2026-12-10",
                    "3A",
                    "CNF",
                    "B2 / 45 (Lower)",
                    true
            ),
            "2345678901", new PnrStatus(
                    "2345678901",
                    "12301",
                    "Howrah Rajdhani Express",
                    "HWH (Howrah Jn)",
                    "NDLS (New Delhi)",
                    "2026-12-12",
                    "2A",
                    "RAC 12",
                    "A1 / RAC 12",
                    false
            ),
            "3456789012", new PnrStatus(
                    "3456789012",
                    "12627",
                    "Karnataka Express",
                    "SBC (KSR Bengaluru)",
                    "NDLS (New Delhi)",
                    "2026-12-15",
                    "SL",
                    "WL 8",
                    "-",
                    false
            ),
            "4567890123", new PnrStatus(
                    "4567890123",
                    "12002",
                    "Bhopal Shatabdi Express",
                    "NDLS (New Delhi)",
                    "RKMP (Rani Kamalapati)",
                    "2026-12-18",
                    "CC",
                    "CAN",
                    "-",
                    true
            )
    );

    public boolean isValidPnr(String pnrNumber) {
        return pnrNumber != null && pnrNumber.matches("\\d{10}");
    }

    public Optional<PnrStatus> findByPnr(String pnrNumber) {
        if (!isValidPnr(pnrNumber)) {
            return Optional.empty();
        }
        return Optional.ofNullable(MOCK_PNRS.get(pnrNumber));
    }

    public List<String> getSamplePnrs() {
        return MOCK_PNRS.keySet().stream().sorted().toList();
    }
}
