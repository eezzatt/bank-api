package com.izzat.bank_api;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.NotNull;

public record CreateAccountRequest(
    @NotBlank String id, 
    @NotBlank String owner, 
    @NotNull @PositiveOrZero Double initialBalance
) {}