package com.rikkei.bai1;

import com.bank.digital.transaction.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner {

    private final TransactionService transactionService;

    public DemoRunner(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @Override
    public void run(String... args) {
        System.out.println("\n=== DEMO BÀI 1: AOP Đo hiệu năng ===");
        transactionService.processPayment("ACC-001", 5_000_000.0);
        transactionService.transferFunds("ACC-001", "ACC-002", 1_000_000.0);
        transactionService.checkBalance("ACC-001");
        System.out.println("=== KẾT THÚC DEMO ===\n");
    }
}
