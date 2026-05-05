package com.expense.tracker.service;
import org.springframework.stereotype.Service;
import java.util.*;
import com.expense.tracker.model.*;
import com.expense.tracker.repository.*;
import java.time.LocalDate;

@Service
public class MockBankService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public MockBankService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public String createLinkToken() {
        return "link-sandbox-" + UUID.randomUUID().toString();
    }

    public String exchangePublicToken(String publicToken) {
        return "access-sandbox-" + UUID.randomUUID().toString();
    }

    public void syncAccountsAndTransactions(String accessToken) {
        Account acc = new Account();
        acc.setName("Chase Checking (Mock Synced)");
        acc.setType("bank");
        acc.setInitialBalance(1500.00);
        acc = accountRepository.save(acc);

        Transaction tx = new Transaction();
        tx.setAccountId(acc.getId());
        tx.setAmount(45.50);
        tx.setType("expense");
        tx.setCategory("Food");
        tx.setDate(LocalDate.now());
        tx.setNotes("Mock Bank Sync");
        transactionRepository.save(tx);
    }
}
