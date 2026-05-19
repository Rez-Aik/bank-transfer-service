package com.bank.transfer.repository;

import com.bank.transfer.model.Audit;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AuditRepository extends JpaRepository<Audit, Long> {
}
