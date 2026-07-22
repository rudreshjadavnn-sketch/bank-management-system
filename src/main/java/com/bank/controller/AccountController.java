package com.bank.controller;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.Customer;
import com.bank.model.SavingsAccount;
import com.bank.service.AccountService;
import com.bank.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private CustomerService customerService;

    // Create Account Page
    @GetMapping("/account/create")
    public String createAccountPage(Model model) {

        model.addAttribute("account", new Account());

        model.addAttribute(
                "customers",
                customerService.getAllCustomers()
        );

        return "create_account";
    }

    // Save Account
    @PostMapping("/account/save")
    public String saveAccount(@ModelAttribute Account account,
                              @RequestParam Integer customerId) {

        Customer customer = customerService.getCustomerById(customerId);

        Account newAccount;

        if ("Savings".equalsIgnoreCase(account.getAccountType())) {

            SavingsAccount savings = new SavingsAccount();
            savings.setInterestRate(4.0);

            newAccount = savings;

        } else {

            CurrentAccount current = new CurrentAccount();
            current.setOverdraftLimit(10000.0);

            newAccount = current;
        }

        newAccount.setCustomer(customer);
        newAccount.setAccountNumber(account.getAccountNumber());
        newAccount.setAccountType(account.getAccountType());
        newAccount.setBranch(account.getBranch());
        newAccount.setBalance(account.getBalance());
        newAccount.setOpeningDate(account.getOpeningDate());
        newAccount.setStatus("Active");

        accountService.createAccount(newAccount);

        return "redirect:/account/create?success";
    }

    // Account Details
    @GetMapping("/account/details")
    public String accountDetails(@RequestParam String accountNumber,
                                 Model model) {

        model.addAttribute(
                "account",
                accountService.getAccount(accountNumber)
        );

        return "account_details";
    }
}