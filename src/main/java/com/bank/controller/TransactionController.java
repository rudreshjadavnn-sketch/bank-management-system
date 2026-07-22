package com.bank.controller;

import com.bank.model.Account;
import com.bank.service.AccountService;
import com.bank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private AccountService accountService;

    // Deposit Page
    @GetMapping("/deposit")
    public String depositPage() {
        return "deposit";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String accountNumber,
                          @RequestParam BigDecimal amount,
                          @RequestParam String remarks) {

        transactionService.deposit(accountNumber, amount, remarks);

        return "redirect:/deposit?success";
    }

    // Withdraw Page
    @GetMapping("/withdraw")
    public String withdrawPage() {
        return "withdraw";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String accountNumber,
                           @RequestParam BigDecimal amount,
                           @RequestParam String remarks) {

        transactionService.withdraw(accountNumber, amount, remarks);

        return "redirect:/withdraw?success";
    }

// Transfer Page
@GetMapping("/transfer")
public String transferPage() {

    return "transfer";

}

// Transfer Money
@PostMapping("/transfer")
public String transfer(

        @RequestParam String fromAccount,

        @RequestParam String toAccount,

        @RequestParam BigDecimal amount,

        @RequestParam String remarks) {

    transactionService.transfer(
            fromAccount,
            toAccount,
            amount,
            remarks
    );

    return "redirect:/transfer?success";

}

    // Balance
    @GetMapping("/balance")
    public String balance(@RequestParam(required = false) String accountNumber,
                          Model model) {

        if (accountNumber != null) {
            model.addAttribute(
                    "account",
                    accountService.getAccount(accountNumber)
            );
        }

        return "balance";
    }

    // Transactions
    @GetMapping("/transactions")
    public String transactions(@RequestParam String accountNumber,
                               Model model) {

        Account account =
                accountService.getAccount(accountNumber);

        model.addAttribute(
                "transactions",
                transactionService.history(account)
        );

        model.addAttribute("account", account);

        return "transactions";
    }

}