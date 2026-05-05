package com.expense.tracker.controller;
import com.expense.tracker.model.Account;
import com.expense.tracker.repository.AccountRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class AccountController {
    private final AccountRepository accountRepository;
    public AccountController(AccountRepository accountRepository) { this.accountRepository = accountRepository; }

    @GetMapping
    public List<Account> getAccounts() { return accountRepository.findAll(); }

    @PostMapping
    public Account addAccount(@RequestBody Account account) { return accountRepository.save(account); }
}
