package com.bank.transfer.service;

import com.bank.transfer.util.TransferEventType;

public interface TransferPayloadResolver {
    Object resolvePayload(Long id, TransferEventType type);
}
