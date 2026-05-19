package com.bank.transfer.service;


import com.bank.transfer.dto.AccountDetailsDto;
import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.kafka.producer.TransferProducer;

import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.model.AccountTransfer;
import com.bank.transfer.model.CardTransfer;
import com.bank.transfer.model.PhoneTransfer;
import com.bank.transfer.repository.AccountTransferRepository;
import com.bank.transfer.repository.CardTransferRepository;
import com.bank.transfer.repository.PhoneTransferRepository;
import com.bank.transfer.util.AuditResultHolder;
import com.bank.transfer.util.TransferAntifraudRequest;
import com.bank.transfer.util.TransferEventType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static com.bank.transfer.util.ValidationConstants.OPERATION_FAILED_FUNDS;
import static com.bank.transfer.util.ValidationConstants.OPERATION_FAILED_RECIPIENT;
import static com.bank.transfer.util.ValidationConstants.OPERATION_SUCCESS;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransferServiceImpl implements TransferService {
    private final AccountTransferRepository accountTransferRepository;
    private final AccountTransferMapper accountTransferMapper;
    private final CardTransferRepository cardTransferRepository;
    private final CardTransferMapper cardTransferMapper;
    private final PhoneTransferRepository phoneTransferRepository;
    private final PhoneTransferMapper phoneTransferMapper;
    private final TransferProducer transferProducer;
    private final AccountDetailsStorage storage;

    @Override
    @Transactional
    public void processAccountTransfer(AccountTransferDto dto) {
        log.info("Starting account transfer: {}, id = {}", dto, dto.getId());
        try {
            final AccountTransfer entity = accountTransferMapper.dtoToEntity(dto);
            final AccountTransfer savedEntity = accountTransferRepository.save(entity);
            log.info("Saved account transfer to DB: {}", entity);
            final TransferAntifraudRequest request = new TransferAntifraudRequest(
                    savedEntity.getId(),
                    dto.getAccountDetailsId(),
                    dto.getAccountNumber(),
                    dto.getAmount(),
                    TransferEventType.ACCOUNT_TRANSFER
            );
            transferProducer.sendToAntifraud(request);
            log.info("Sent account transfer to Antifraud: {}, id = {}", dto, dto.getId());
        } catch (Exception e) {
            log.error("Error processing account transfer: {}", dto, e);
            throw e;
        }
    }

    @Override
    @Transactional
    public void processCardTransfer(CardTransferDto dto) {
        log.info("Starting card transfer: {}, id = {}", dto, dto.getId());
        try {
            final CardTransfer entity = cardTransferMapper.dtoToEntity(dto);
            final CardTransfer savedEntity = cardTransferRepository.save(entity);
            log.info("Saved card transfer to DB: {}", entity);
            final TransferAntifraudRequest request = new TransferAntifraudRequest(
                    savedEntity.getId(),
                    dto.getAccountDetailsId(),
                    dto.getCardNumber(),
                    dto.getAmount(),
                    TransferEventType.CARD_TRANSFER
            );
            transferProducer.sendToAntifraud(request);
            log.info("Sent card transfer to Antifraud: {}, id = {}", dto, dto.getId());
        } catch (Exception e) {
            log.error("Error processing card transfer: {}", dto, e);
            throw e;
        }
    }

    @Override
    @Transactional
    public void processPhoneTransfer(PhoneTransferDto dto) {
        log.info("Starting phone transfer: : {}, id = {}", dto, dto.getId());
        try {
            final PhoneTransfer entity = phoneTransferMapper.dtoToEntity(dto);
            log.info("Saved phone transfer to DB: {}", entity);
            final PhoneTransfer savedEntity = phoneTransferRepository.save(entity);
            final TransferAntifraudRequest request = new TransferAntifraudRequest(
                    savedEntity.getId(),
                    dto.getAccountDetailsId(),
                    dto.getPhoneNumber(),
                    dto.getAmount(),
                    TransferEventType.PHONE_TRANSFER
            );
            transferProducer.sendToAntifraud(request);
            log.info("Sent phone transfer to Antifraud: {}, id = {}", dto, dto.getId());
        } catch (Exception e) {
            log.error("Error processing phone transfer: {}", dto, e);
            throw e;
        }
    }

    @Override
    @Transactional
    public void finalizeTransfer(Long id, TransferEventType transferType, boolean antifraudPassed) {
        log.info("Starting finalizeTransfer. transferType={}, id={}, antifraudPassed={}",
                transferType,
                id,
                antifraudPassed);

        if (!antifraudPassed) {
            log.warn("Transfer rejected by antifraud. transferType={}, id={}", transferType, id);
            AuditResultHolder.set("REJECTED_ANTIFRAUD");
            return;
        }

        switch (transferType) {
            case ACCOUNT_TRANSFER -> processAccountFinalization(id);
            case CARD_TRANSFER -> processCardFinalization(id);
            case PHONE_TRANSFER -> processPhoneFinalization(id);
            default -> {
                log.error("Unknown transfer type: {}", transferType);
                throw new IllegalArgumentException("Unsupported transfer type: " + transferType);
            }
        }
    }

    @Override
    public void processAccountFinalization(Long id) {
        final AccountTransfer entity = accountTransferRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("AccountTransfer not found for id={}", id);
                    return new RuntimeException("AccountTransfer not found");
                });

        final AccountTransferDto dto = accountTransferMapper.entityToDto(entity);
        handleTransferLogic(dto.getAccountDetailsId(), dto.getAccountNumber(), dto.getAmount(), id,
                TransferEventType.ACCOUNT_TRANSFER);
    }

    @Override
    public void processCardFinalization(Long id) {
        final CardTransfer entity = cardTransferRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("CardTransfer not found for id={}", id);
                    return new RuntimeException("CardTransfer not found");
                });

        final CardTransferDto dto = cardTransferMapper.entityToDto(entity);
        handleTransferLogic(dto.getAccountDetailsId(), dto.getCardNumber(), dto.getAmount(), id,
                TransferEventType.CARD_TRANSFER);
    }

    @Override
    public void processPhoneFinalization(Long id) {
        final PhoneTransfer entity = phoneTransferRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("PhoneTransfer not found for id={}", id);
                    return new RuntimeException("PhoneTransfer not found");
                });

        final PhoneTransferDto dto = phoneTransferMapper.entityToDto(entity);
        handleTransferLogic(dto.getAccountDetailsId(), dto.getPhoneNumber(), dto.getAmount(), id,
                TransferEventType.PHONE_TRANSFER);
    }

    @Override
    public void handleTransferLogic(Long senderId, Long recipientId, BigDecimal amount, Long transferId,
                                    TransferEventType operationType) {
        final AccountDetailsDto from = storage.findByAccountDetailsId(senderId).orElse(null);
        final AccountDetailsDto to = switch (operationType) {
            case ACCOUNT_TRANSFER -> storage.findByAccountNumber(recipientId).orElse(null);
            case CARD_TRANSFER    -> storage.findByCardNumber(recipientId).orElse(null);
            case PHONE_TRANSFER   -> storage.findByPhoneNumber(recipientId).orElse(null);
        };

        if (from == null || to == null) {
            log.warn("Recipient not found for {} transfer. id={}, accountDetailsId={}, to={}", operationType,
                    transferId, senderId, recipientId);
            AuditResultHolder.set(OPERATION_FAILED_RECIPIENT);
            return;
        }

        if (from.getBalance().compareTo(amount) < 0) {
            log.warn("Insufficient funds. id={}, amount={}", transferId, amount);
            AuditResultHolder.set(OPERATION_FAILED_FUNDS);
            return;
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
        transferProducer.sendAccountResults(List.of(from, to));

        log.info("{} transfer completed successfully. id={}, amount={}", operationType, transferId, amount);
        AuditResultHolder.set(OPERATION_SUCCESS);
    }
}
