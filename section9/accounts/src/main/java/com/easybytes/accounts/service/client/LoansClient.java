package com.easybytes.accounts.service.client;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.easybytes.accounts.dto.LoansDto;

@HttpExchange("/api")
public interface LoansClient {

    @GetExchange(value="/fetch", accept="application/json")
    ResponseEntity<LoansDto>fetchLoanDetails(
        @RequestHeader("eazybank-correlation-id") String correlationId,
        @RequestParam String mobileNumber);
}
