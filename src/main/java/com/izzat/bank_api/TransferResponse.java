package com.izzat.bank_api;

public record TransferResponse(
    String fromId, 
    String toId, 
    double amount, 
    double fromBalance, 
    double toBalance
) {}
