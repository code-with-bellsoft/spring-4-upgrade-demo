package dev.cyberjar.migrationdemo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateDataFragmentRequest(

        @NotBlank
        String label,

        @NotBlank
        String sourceNode,

        @NotNull
        @Positive
        BigDecimal accessFee,

        @NotNull
        LocalDate capturedAt
) {
}