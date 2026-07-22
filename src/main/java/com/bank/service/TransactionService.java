package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountService accountService;

    // Save Transaction
    public Transaction save(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    // Deposit
    public void deposit(String accountNumber,
                        BigDecimal amount,
                        String remarks) {

        Account account =
                accountService.deposit(accountNumber, amount);

        Transaction transaction =
                new Transaction(
                        account,
                        "Deposit",
                        amount,
                        remarks
                );

        transactionRepository.save(transaction);
    }

    // Withdraw
    public void withdraw(String accountNumber,
                         BigDecimal amount,
                         String remarks) {

        Account account =
                accountService.withdraw(accountNumber, amount);

        Transaction transaction =
                new Transaction(
                        account,
                        "Withdraw",
                        amount,
                        remarks
                );

        transactionRepository.save(transaction);
    }

    // History
    public List<Transaction> history(Account account) {

        return transactionRepository
                .findByAccountOrderByTransactionDateDesc(account);
    }

    // Transfer Money
public void transfer(String fromAccountNumber,
                     String toAccountNumber,
                     BigDecimal amount,
                     String remarks) {

    accountService.transfer(
            fromAccountNumber,
            toAccountNumber,
            amount
    );

    Account sender =
            accountService.getAccount(fromAccountNumber);

    Account receiver =
            accountService.getAccount(toAccountNumber);

    Transaction senderTransaction =
            new Transaction(
                    sender,
                    "Transfer",
                    amount,
                    "Transferred To : "
                            + toAccountNumber
                            + " | "
                            + remarks
            );

    Transaction receiverTransaction =
            new Transaction(
                    receiver,
                    "Transfer",
                    amount,
                    "Received From : "
                            + fromAccountNumber
                            + " | "
                            + remarks
            );

    transactionRepository.save(senderTransaction);
    transactionRepository.save(receiverTransaction);

}
}