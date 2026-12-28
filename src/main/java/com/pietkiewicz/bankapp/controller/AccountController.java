package com.pietkiewicz.bankapp.controller;

import com.pietkiewicz.bankapp.dto.AccountResponseDTO;
import com.pietkiewicz.bankapp.entity.Account;
import com.pietkiewicz.bankapp.service.AccountService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    private AccountResponseDTO map(Account account) {
        return AccountResponseDTO.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .build();
    }

    @GetMapping
    public ResponseEntity<Page<AccountResponseDTO>> getAll(Pageable pageable) {

        Page<AccountResponseDTO> result = accountService
                .getAllAccounts(pageable)
                .map(this::map);

        return ResponseEntity.ok(result);
    }
}