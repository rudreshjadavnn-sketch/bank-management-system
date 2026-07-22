package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Customer;
import com.bank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    // Create Account
    public Account createAccount(Account account) {

        if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
            throw new RuntimeException("Account Number Already Exists.");
        }

        return accountRepository.save(account);
    }

    // Find by Account Number
    public Account getAccount(String accountNumber) {

        Optional<Account> account =
                accountRepository.findByAccountNumber(accountNumber);

        return account.orElse(null);
    }

    // Customer Accounts
    public List<Account> getAccounts(Customer customer) {
        return accountRepository.findByCustomer(customer);
    }

    // Deposit
    public Account deposit(String accountNumber, BigDecimal amount) {

        Account account = getAccount(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account Not Found");
        }

        account.setBalance(account.getBalance().add(amount));

        return accountRepository.save(account);
    }

    // Withdraw
    public Account withdraw(String accountNumber, BigDecimal amount) {

        Account account = getAccount(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account Not Found");
        }

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient Balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        return accountRepository.save(account);
    }

    // Transfer Money
public void transfer(String fromAccountNumber,
                     String toAccountNumber,
                     BigDecimal amount) {

    Account fromAccount = getAccount(fromAccountNumber);
    Account toAccount = getAccount(toAccountNumber);

    if (fromAccount == null) {
        throw new RuntimeException("Sender Account Not Found");
    }

    if (toAccount == null) {
        throw new RuntimeException("Receiver Account Not Found");
    }

    if (fromAccount.getBalance().compareTo(amount) < 0) {
        throw new RuntimeException("Insufficient Balance");
    }

    fromAccount.setBalance(
            fromAccount.getBalance().subtract(amount)
    );

    toAccount.setBalance(
            toAccount.getBalance().add(amount)
    );

    accountRepository.save(fromAccount);
    accountRepository.save(toAccount);
}

    // Save
    public Account save(Account account) {
        return accountRepository.save(account);
    }
}