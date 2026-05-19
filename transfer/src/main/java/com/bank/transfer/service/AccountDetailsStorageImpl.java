package com.bank.transfer.service;

import com.bank.transfer.dto.AccountDetailsDto;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AccountDetailsStorageImpl implements AccountDetailsStorage {

    private final Map<Long, AccountDetailsDto> accountDetailsById = new ConcurrentHashMap<>();
    private final Map<Long, AccountDetailsDto> byAccountNumber = new ConcurrentHashMap<>();
    private final Map<Long, AccountDetailsDto> byCardNumber = new ConcurrentHashMap<>();
    private final Map<Long, AccountDetailsDto> byPhoneNumber = new ConcurrentHashMap<>();

    public void save(AccountDetailsDto dto) {
        if (dto.getAccountDetailsId() != null) {
            accountDetailsById.put(dto.getAccountDetailsId(), dto);
        }
        if (dto.getAccountNumber() != null) {
            byAccountNumber.put(dto.getAccountNumber(), dto);
        }
        if (dto.getCardNumber() != null) {
            byCardNumber.put(dto.getCardNumber(), dto);
        }
        if (dto.getPhoneNumber() != null) {
            byPhoneNumber.put(dto.getPhoneNumber(), dto);
        }
    }

    public Optional<AccountDetailsDto> findByAccountDetailsId(Long id) {
        return Optional.ofNullable(accountDetailsById.get(id));
    }

    public Optional<AccountDetailsDto> findByAccountNumber(Long number) {
        return Optional.ofNullable(byAccountNumber.get(number));
    }

    public Optional<AccountDetailsDto> findByCardNumber(Long number) {
        return Optional.ofNullable(byCardNumber.get(number));
    }

    public Optional<AccountDetailsDto> findByPhoneNumber(Long number) {
        return Optional.ofNullable(byPhoneNumber.get(number));
    }
}
