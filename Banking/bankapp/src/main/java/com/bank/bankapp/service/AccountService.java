package com.bank.bankapp.service;

import java.util.List;

import com.bank.bankapp.dto.AccountDto;

public interface AccountService 
{
    AccountDto createAccount(AccountDto accountDto);  //To create accounts
    
    AccountDto getAccountById(Long id); //To return accounts

    AccountDto deposit(Long id, double amount);

    AccountDto withdraw(Long id, double amount);

    List<AccountDto> getAllAccounts();

    void deleteAccount(Long id);

}
