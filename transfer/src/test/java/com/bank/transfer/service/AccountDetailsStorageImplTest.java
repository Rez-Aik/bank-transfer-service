package com.bank.transfer.service;

import com.bank.transfer.dto.AccountDetailsDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static com.bank.transfer.util.DataClassTest.ACCOUNT_DETAILS_DTO;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AccountDetailsStorageImplTest {
    private AccountDetailsStorageImpl storage;
    private final AccountDetailsDto dto = ACCOUNT_DETAILS_DTO;

    @BeforeEach
    void setUp() {
        storage = new AccountDetailsStorageImpl();
        storage.save(dto);
    }

    @Test
    void findByAccountDetailsId() {
        Optional<AccountDetailsDto> result = storage.findByAccountDetailsId(dto.getAccountDetailsId());
        assertTrue(result.isPresent());
        assertEquals(dto, result.get());
    }

    @Test
    void findByAccountNumber() {
        Optional<AccountDetailsDto> result = storage.findByAccountNumber(dto.getAccountNumber());
        assertTrue(result.isPresent());
        assertEquals(dto, result.get());
    }

    @Test
    void findByCardNumber() {
        Optional<AccountDetailsDto> result = storage.findByCardNumber(dto.getCardNumber());
        assertTrue(result.isPresent());
        assertEquals(dto, result.get());
    }

    @Test
    void findByPhoneNumber() {
        Optional<AccountDetailsDto> result = storage.findByPhoneNumber(dto.getPhoneNumber());
        assertTrue(result.isPresent());
        assertEquals(dto, result.get());
    }
}
