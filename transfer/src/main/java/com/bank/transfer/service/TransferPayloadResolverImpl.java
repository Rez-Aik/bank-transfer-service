package com.bank.transfer.service;

import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.repository.AccountTransferRepository;
import com.bank.transfer.repository.CardTransferRepository;
import com.bank.transfer.repository.PhoneTransferRepository;
import com.bank.transfer.util.TransferEventType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class TransferPayloadResolverImpl implements TransferPayloadResolver {
    private final AccountTransferRepository accountTransferRepository;
    private final CardTransferRepository cardTransferRepository;
    private final PhoneTransferRepository phoneTransferRepository;
    private final AccountTransferMapper accountTransferMapper;
    private final CardTransferMapper cardTransferMapper;
    private final PhoneTransferMapper phoneTransferMapper;

    @Override
    public Object resolvePayload(Long id, TransferEventType type) {
        return switch (type) {
            case ACCOUNT_TRANSFER -> accountTransferRepository.findById(id)
                    .map(accountTransferMapper::entityToDto)
                    .orElse(null);
            case CARD_TRANSFER -> cardTransferRepository.findById(id)
                    .map(cardTransferMapper::entityToDto)
                    .orElse(null);
            case PHONE_TRANSFER -> phoneTransferRepository.findById(id)
                    .map(phoneTransferMapper::entityToDto)
                    .orElse(null);
        };
    }
}
