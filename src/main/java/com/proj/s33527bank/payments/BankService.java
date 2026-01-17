package com.proj.s33527bank.payments;

import com.proj.s33527bank.transactions.TransactionResult;
import com.proj.s33527bank.transactions.TransactionStatus;
import com.proj.s33527bank.users.User;
import com.proj.s33527bank.users.UserRegistration;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BankService {

    private final UserRegistration userRegistration;

    public BankService(UserRegistration userRegistration) {
        this.userRegistration = userRegistration;
    }

    // 1. Rejestracja klienta
    public void registerUser(Long id, BigDecimal initialBalance) {
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Saldo początkowe nie może być ujemne");
        }
        User user = new User(id, initialBalance);
        userRegistration.addUser(user);
    }

    // 2. Zlecenie przelewu
    public TransactionResult makeTransfer(Long userId, BigDecimal amount) {
        User user = userRegistration.getUserById(userId);

        // KROK 1: Sprawdzenie czy użytkownik istnieje (bez Optionala)
        if (user == null) {
            return new TransactionResult(TransactionStatus.DECLINED, null);
        }

        BigDecimal currentBalance = user.getBalance();

        // KROK 2: Sprawdzenie salda
        if (currentBalance.compareTo(amount) < 0) {
            return new TransactionResult(TransactionStatus.DECLINED, currentBalance);
        }

        // Wykonanie przelewu
        BigDecimal newBalance = currentBalance.subtract(amount);
        user.setBalance(newBalance);

        return new TransactionResult(TransactionStatus.ACCEPTED, newBalance);
    }

    // 3. Wpłata pieniędzy
    public TransactionResult depositMoney(Long userId, BigDecimal amount) {
        User user = userRegistration.getUserById(userId);

        // KROK 1: Sprawdzenie czy użytkownik istnieje
        if (user == null) {
            return new TransactionResult(TransactionStatus.DECLINED, null);
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return new TransactionResult(TransactionStatus.DECLINED, user.getBalance());
        }

        // Wykonanie wpłaty
        BigDecimal newBalance = user.getBalance().add(amount);
        user.setBalance(newBalance);

        return new TransactionResult(TransactionStatus.ACCEPTED, newBalance);
    }

    // 4. Odczyt danych klienta
    public User getUserInfo(Long userId) {
        User user = userRegistration.getUserById(userId);

        if (user == null) {
            throw new RuntimeException("Użytkownik nie znaleziony");
        }

        return user;
    }
}