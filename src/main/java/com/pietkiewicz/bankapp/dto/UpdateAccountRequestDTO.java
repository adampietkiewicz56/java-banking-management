package com.pietkiewicz.bankapp.dto;


import com.pietkiewicz.bankapp.entity.AccountStatus;

import java.math.BigDecimal;

public record UpdateAccountRequestDTO(String ownerName, BigDecimal balance, AccountStatus status) {
}
