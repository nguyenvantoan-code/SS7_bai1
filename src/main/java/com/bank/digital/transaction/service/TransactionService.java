package com.bank.digital.transaction.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public boolean processPayment(String accountNumber, double amount) {
        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber + " - Số tiền: " + amount);
        try { Thread.sleep(150); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        return true;
    }

    public boolean transferFunds(String fromAccount, String toAccount, double amount) {
        System.out.println("SERVICE: Chuyển khoản " + amount + " từ " + fromAccount + " đến " + toAccount);
        try { Thread.sleep(200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        return true;
    }

    public double checkBalance(String accountNumber) {
        System.out.println("SERVICE: Kiểm tra số dư tài khoản " + accountNumber);
        try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        return 9_999_999.0;
    }
}
