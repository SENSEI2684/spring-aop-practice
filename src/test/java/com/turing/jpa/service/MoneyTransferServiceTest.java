package com.turing.jpa.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.jpa.dao.BankAccountDao;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MoneyTransferServiceTest {
	
	@Autowired
	MoneyTransferService transferService;
	
	
	@Test
	void transferTest()
	{
		try
		{
			this.transferService.sendMoney(1L, 3L, 500);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}