package com.pietkiewicz.bankapp.service;

import com.pietkiewicz.bankapp.dto.AccountResponseDTO;
import com.pietkiewicz.bankapp.dto.CreateAccountRequestDTO;
import com.pietkiewicz.bankapp.dto.UpdateAccountRequestDTO;
import com.pietkiewicz.bankapp.entity.Account;
import com.pietkiewicz.bankapp.repository.AccountRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import com.pietkiewicz.bankapp.exception.NotFoundException;

import java.util.List;

@Service
@Transactional(readOnly=true)
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<AccountResponseDTO> findAll() {
        return accountRepository.findAll()
                .stream()
                .sorted((a, b) -> a.getId().compareTo(b.getId()))
                .map(AccountResponseDTO::from)
                .toList();
    }

    public AccountResponseDTO findById(Long id) {
        return AccountResponseDTO.from(getAccount(id));
    }

    private Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Account not found"));
    }

    @Transactional
    public AccountResponseDTO create(CreateAccountRequestDTO request) {


        Account account = new Account();

        account.setOwnerName(request.ownerName());
        account.setBalance(request.balance());
        account.setStatus(request.status());

        Account saved = accountRepository.save(account);

        return AccountResponseDTO.from(saved);
    }

    @Transactional
    public AccountResponseDTO update(Long id, UpdateAccountRequestDTO request) {

        Account account = getAccount(id);

        account.setOwnerName(request.ownerName());
        account.setBalance(request.balance());
        account.setStatus(request.status());

        Account saved = accountRepository.save(account);


        return AccountResponseDTO.from(saved);
    }

    @Transactional
    public void delete(Long id) {
        Account account = getAccount(id);
        accountRepository.delete(account);
    }


}