package com.bank.transfer.mapper;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.model.AccountTransfer;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface AccountTransferMapper {
    AccountTransferDto entityToDto(AccountTransfer entity);
    AccountTransfer dtoToEntity(AccountTransferDto dto);
}
