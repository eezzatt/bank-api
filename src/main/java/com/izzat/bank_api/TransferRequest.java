package com.izzat.bank_api;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotNull;

public record TransferRequest(
    @NotBlank String fromId, 
    @NotBlank String toId, 
    @NotNull @Positive Double amount
) {}
