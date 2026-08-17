package dev.cyberjar.migrationdemo;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DataFragmentResponse(
        Long id,
        String label,
        String sourceNode,
        BigDecimal accessFee,
        LocalDate capturedAt
) {

    public static DataFragmentResponse from(DataFragment fragment) {
        return new DataFragmentResponse(
                fragment.getId(),
                fragment.getLabel(),
                fragment.getSourceNode(),
                fragment.getAccessFee(),
                fragment.getCapturedAt()
        );
    }
}