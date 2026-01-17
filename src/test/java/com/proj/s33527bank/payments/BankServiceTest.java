package com.proj.s33527bank.payments;

import com.proj.s33527bank.transactions.TransactionResult;
import com.proj.s33527bank.transactions.TransactionStatus;
import com.proj.s33527bank.users.User;
import com.proj.s33527bank.users.UserRegistration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BankServiceTest {

    @Mock
    private UserRegistration userRegistration;

    @InjectMocks
    private BankService bankService;

    @Test
    void shouldTransferMoneySuccessfully() {
        // Given
        Long userId = 1L;
        User user = new User(userId, new BigDecimal("1000"));
        when(userRegistration.getUserById(userId)).thenReturn(user);

        // When
        TransactionResult result = bankService.makeTransfer(userId, new BigDecimal("200"));

        // Then
        assertEquals(TransactionStatus.ACCEPTED, result.getStatus());
        assertEquals(new BigDecimal("800"), result.getNewBalance());
    }

    @Test
    void shouldDeclineTransferIfUserNotFound() {
        // Given
        Long userId = 99L;
        when(userRegistration.getUserById(userId)).thenReturn(null);

        // When
        TransactionResult result = bankService.makeTransfer(userId, new BigDecimal("100"));

        // Then
        assertEquals(TransactionStatus.DECLINED, result.getStatus());
    }
}