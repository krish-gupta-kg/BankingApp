package com.bank.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.bankapp.entity.Account;

//Is able to perform CRUD operations due to extending jpaRepo
public interface AccountRepository extends JpaRepository<Account, Long>  // Parameters - Entity name (Account), dataType of primaryKey
{
    
}
