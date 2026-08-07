package com.aja.bank.main;

import java.util.Scanner;

import com.aja.bank.main.auth.AuthMenu;
import com.aja.bank.main.auth.LoginService;
import com.aja.bank.main.auth.LoginServiceImpl;
import com.aja.bank.main.repository.AccountRepository;
import com.aja.bank.main.repository.AuditRepository;
import com.aja.bank.main.repository.CustomerRepository;
import com.aja.bank.main.repository.TransactionRepository;
import com.aja.bank.main.repository.impl.AccountRepositoryImpl;
import com.aja.bank.main.repository.impl.AuditRepositoryImpl;
import com.aja.bank.main.repository.impl.CustomerRepositoryImpl;
import com.aja.bank.main.repository.impl.TransactionRepositoryImpl;
import com.aja.bank.main.service.CustomerService;
import com.aja.bank.main.service.TransactionService;
import com.aja.bank.main.service.AuditService;
import com.aja.bank.main.service.impl.AccountServiceImpl;
import com.aja.bank.main.service.impl.AuditServiceImpl;
import com.aja.bank.main.service.impl.CustomerServiceImpl;
import com.aja.bank.main.service.impl.TransactionServiceImpl;
import com.aja.bank.main.thread.AuditExecutor;
import com.aja.bank.main.thread.TransactionExecutor;

public class BankingApplication {

	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		try {
		//Audit log
		AuditRepository auditRepository = new AuditRepositoryImpl();
		AuditService auditService = new AuditServiceImpl(auditRepository);
		
				
		//Customer Module
		CustomerRepository customerRepository=new CustomerRepositoryImpl();
		CustomerService  customerService=new CustomerServiceImpl(customerRepository,auditService);
		CustomerMenu customerMenu = new CustomerMenu(customerService, scanner);
		LoginService loginService = new LoginServiceImpl(customerRepository, auditService);
				
		//Account Module
		AccountRepository accountRepository=new AccountRepositoryImpl();
		AccountServiceImpl accountService=new AccountServiceImpl(accountRepository,customerRepository);
		AccountMenu accountMenu=new AccountMenu(accountService,scanner);
		
		//Transaction Module
		TransactionRepository transactionRepository=new TransactionRepositoryImpl();
		TransactionService transactionService=new TransactionServiceImpl(accountRepository, transactionRepository,auditService);
		TransactionMenu transactionMenu=new TransactionMenu(transactionService,scanner);
		
		//Main Menu
		CustomerDashboard customerDashboard = new CustomerDashboard(transactionService, accountService, scanner,loginService);

		AdminDashboard adminDashboard = new AdminDashboard(customerService, accountService, transactionService, customerMenu, accountMenu, transactionMenu, scanner);

		AuthMenu authMenu =  new AuthMenu(loginService, adminDashboard, customerDashboard, scanner,auditService);

		authMenu.start();
		
		}finally {
			AuditExecutor.shutdown();
			TransactionExecutor.shutdown();
            scanner.close();
		}
		
		
		
	}

}
