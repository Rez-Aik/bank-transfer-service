package com.bank.transfer.repository;

import com.bank.transfer.model.AccountTransfer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AccountTransferRepository extends JpaRepository<AccountTransfer, Long> {
}
