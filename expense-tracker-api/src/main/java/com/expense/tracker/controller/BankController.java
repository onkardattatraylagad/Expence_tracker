package com.expense.tracker.controller;
import com.expense.tracker.service.MockBankService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/bank")
@CrossOrigin(origins = "*")
public class BankController {
    private final MockBankService bankService;
    public BankController(MockBankService bankService) { this.bankService = bankService; }

    @PostMapping("/create-link-token")
    public Map<String, String> createLinkToken() {
        return Map.of("link_token", bankService.createLinkToken());
    }

    @PostMapping("/exchange-public-token")
    public Map<String, String> exchangeToken(@RequestBody Map<String, String> body) {
        String publicToken = body.get("public_token");
        String accessToken = bankService.exchangePublicToken(publicToken);
        bankService.syncAccountsAndTransactions(accessToken);
        return Map.of("message", "Bank linked successfully and data synced!", "access_token", accessToken);
    }
}
