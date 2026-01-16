package com.turing.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turing.jpa.model.entity.BankAccount;


@Repository
public interface BankAccountDao extends JpaRepository<BankAccount, Long>{

}

