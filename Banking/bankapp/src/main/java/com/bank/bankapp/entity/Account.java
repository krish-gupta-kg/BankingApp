package com.bank.bankapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "accounts")    // Configure Table details
@Entity                     //To make the class a JPA Entity

public class Account {
    @Id                     //Makes id as primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //primary key value gets generated automatiicaly
    private Long id;

    @Column(name = "account_holder_name")   //Configures coloumn name for this field
    private String accountHolderName;
    private double balance;
}

