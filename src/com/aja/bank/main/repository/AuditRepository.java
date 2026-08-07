package com.aja.bank.main.repository;

import java.util.List;

import com.aja.bank.main.model.AuditLog;

public interface AuditRepository {
	
    boolean save(AuditLog auditLog);

    List<AuditLog> findAll();


}
