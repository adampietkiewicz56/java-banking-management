package com.pietkiewicz.bankapp.dto;

import com.pietkiewicz.bankapp.entity.Account;
import com.pietkiewicz.bankapp.entity.AccountStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;




public record AccountResponseDTO(Long id, String ownerName, BigDecimal balance, AccountStatus status) {

   public static AccountResponseDTO from(Account account) {
        return new AccountResponseDTO(
                account.getId(),
                account.getOwnerName(),
                account.getBalance(),
                account.getStatus());
   }
}