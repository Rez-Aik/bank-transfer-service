package com.bank.transfer.mapper;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.model.CardTransfer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CardTransferMapper {
    CardTransferDto entityToDto(CardTransfer entity);
    CardTransfer dtoToEntity(CardTransferDto dto);
}
