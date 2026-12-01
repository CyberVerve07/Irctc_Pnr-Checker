package org.example.irctc_pnrchecker.controller;

import org.example.irctc_pnrchecker.model.PnrStatus;
import org.example.irctc_pnrchecker.service.PnrService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * REST endpoints for checking IRCTC PNR status.
 */
@RestController
@RequestMapping("/api/pnr")
public class PnrController {

    private final PnrService pnrService;

    public PnrController(PnrService pnrService) {
        this.pnrService = pnrService;
    }

    @GetMapping("/{pnrNumber}")
    public ResponseEntity<?> getPnrStatus(@PathVariable String pnrNumber) {
        String trimmed = pnrNumber == null ? "" : pnrNumber.trim();
        if (!pnrService.isValidPnr(trimmed)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Please enter a valid 10-digit PNR number."));
        }

        return pnrService.findByPnr(trimmed)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "PNR " + trimmed + " not found. Try a sample PNR like 1234567890.")));
    }

    @GetMapping("/samples")
    public List<String> getSamplePnrs() {
        return pnrService.getSamplePnrs();
    }
}
