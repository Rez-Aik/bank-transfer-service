package com.bank.transfer.mapper;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.model.PhoneTransfer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PhoneTransferMapper {
    PhoneTransferDto entityToDto(PhoneTransfer entity);
    PhoneTransfer dtoToEntity(PhoneTransferDto dto);
}
