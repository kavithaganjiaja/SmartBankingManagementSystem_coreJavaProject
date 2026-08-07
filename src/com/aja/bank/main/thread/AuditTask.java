package com.aja.bank.main.thread;

import com.aja.bank.main.service.AuditService;

public class AuditTask implements Runnable {

    private final AuditService auditService;
    private final String username;
    private final String role;
    private final String action;
    private final String description;

    public AuditTask(AuditService auditService,
                     String username,
                     String role,
                     String action,
                     String description) {

        this.auditService = auditService;
        this.username = username;
        this.role = role;
        this.action = action;
        this.description = description;
    }

    @Override
    public void run() {

        auditService.log(
                username,
                role,
                action,
                description);

    }
}