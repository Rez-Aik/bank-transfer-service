package com.bank.transfer.service;

import com.bank.transfer.dto.AccountDetailsDto;

import java.util.Optional;

public interface AccountDetailsStorage {
    void save(AccountDetailsDto dto);
    Optional<AccountDetailsDto> findByAccountDetailsId(Long id);
    Optional<AccountDetailsDto> findByAccountNumber(Long number);
    Optional<AccountDetailsDto> findByCardNumber(Long number);
    Optional<AccountDetailsDto> findByPhoneNumber(Long number);
}
