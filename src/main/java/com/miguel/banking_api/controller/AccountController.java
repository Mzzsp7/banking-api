package com.miguel.banking_api.controller;

import com.miguel.banking_api.dto.AccountResponse;
import com.miguel.banking_api.dto.CreateAccountRequest;
import com.miguel.banking_api.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public AccountResponse create(@RequestBody CreateAccountRequest request) {
        return service.createAccount(request.getOwnerName());
    }

    @GetMapping
    public List<AccountResponse> list() {
        return service.listAccounts();
    }

    @PutMapping("/{id}/deposit")
    public AccountResponse deposit(@PathVariable Long id,
                                   @RequestParam BigDecimal value) {
        return service.deposit(id, value);
    }

    @PutMapping("/{id}/withdraw")
    public AccountResponse withdraw(@PathVariable Long id,
                                    @RequestParam BigDecimal value) {
        return service.withdraw(id, value);
    }
}