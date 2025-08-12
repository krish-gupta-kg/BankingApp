package com.bank.bankapp.mapper;

import com.bank.bankapp.dto.AccountDto;
import com.bank.bankapp.entity.Account;


public class AccountMapper 
{
    //Converts account dto to account jpa
    public static Account mapToAccount(AccountDto accountDto)
    {
        Account account = new Account(
            accountDto.getId(),
            accountDto.getAccountHolderName(),
            accountDto.getBalance()
        );
        
        return account; 
    }     
    //Converts account jpa to account dto
    public static AccountDto mapToAccountDto(Account account)
    {
        AccountDto accountDto = new AccountDto(
            account.getId(),
            account.getAccountHolderName(),
            account.getBalance()
        );
        return accountDto;
    } 
    
}
