package com.bank.bankapp.service.impl;

import com.bank.bankapp.service.AccountService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.bank.bankapp.dto.AccountDto;
import com.bank.bankapp.entity.Account;
import com.bank.bankapp.mapper.AccountMapper;
import com.bank.bankapp.repository.AccountRepository;

@Service // To create Spring Bean for this Class

public class AccountServiceImpl implements AccountService{
    
    private AccountRepository accountRepository;
    
    public AccountServiceImpl(AccountRepository accountRepository)
    {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto)
    {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepository.save(account); //Saves account jpa entity
        return AccountMapper.mapToAccountDto(savedAccount); //Returns the saved entity
    }
    
    @Override
    public AccountDto getAccountById(Long id)
    {
        Account account = accountRepository.
                findById(id).
                orElseThrow(() -> new RuntimeException("Account does not exist"));
        return AccountMapper.mapToAccountDto(account);
    }

    public AccountDto deposit(Long id, double amount)
    {
        //First check if account exists
        Account account = accountRepository.
        findById(id).
        orElseThrow(() -> new RuntimeException("Account does not exist"));

        //Adds amount to existing balance
        double total = account.getBalance() + amount;
        account.setBalance(total); //Sets the total to the balance and saves the account to db
        Account savedAccount = accountRepository.save(account); //Saves the object to the db
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    public AccountDto withdraw(Long id, double amount)
    {
        Account account = accountRepository.
                findById(id).
                orElseThrow(() -> new RuntimeException("Account does not exist"));

        // If Balance is less than amount
        if (account.getBalance() < amount)
        {
            throw new RuntimeException("Insufficident Amount");
        }
        
        //Withdraw amount and create new total while saving updated info in db
        double total = account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
        
        return AccountMapper.mapToAccountDto(savedAccount);

    }

    @Override
    public List<AccountDto> getAllAccounts() {
        
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map(account -> AccountMapper.mapToAccountDto(account))
                .collect(Collectors.toList());
    
    }

    
    @Override
    public void deleteAccount(Long id) {

        Account account = accountRepository.
                findById(id).
                orElseThrow(() -> new RuntimeException("Account does not exist"));

        accountRepository.deleteById(id);
    }

    
}
