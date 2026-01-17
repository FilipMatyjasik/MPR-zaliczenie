package com.proj.s33527bank.payments;

import com.proj.s33527bank.transactions.TransactionResult;
import com.proj.s33527bank.transactions.TransactionStatus;
import com.proj.s33527bank.users.User;
import com.proj.s33527bank.users.UserRegistration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BankIntegrationTest {

    @Autowired
    private BankService bankService;

    @Autowired
    private UserRegistration userRegistration;

    @Test
    void fullScenarioTest() {
        Long userId = 123L;

        // 1. Rejestracja
        bankService.registerUser(userId, new BigDecimal("500"));
        User user = bankService.getUserInfo(userId);
        assertEquals(new BigDecimal("500"), user.getBalance());

        // 2. Wpłata
        bankService.depositMoney(userId, new BigDecimal("200")); // Mamy 700

        // 3. Przelew
        TransactionResult result = bankService.makeTransfer(userId, new BigDecimal("300")); // Zostaje 400

        assertEquals(TransactionStatus.ACCEPTED, result.getStatus());
        assertEquals(new BigDecimal("400"), result.getNewBalance());
        assertEquals(new BigDecimal("400"), bankService.getUserInfo(userId).getBalance());
    }
}