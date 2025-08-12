package com.bank.bankapp.dto;
//import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data //AutoGenerate ie Lombok
@AllArgsConstructor
public class AccountDto
{
    private Long id;
    private String accountHolderName;
    private double balance;
}
