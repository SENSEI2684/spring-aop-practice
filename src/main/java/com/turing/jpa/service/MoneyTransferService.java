package com.turing.jpa.service;

import com.turing.jpa.service.exception.FinancialException;

public interface MoneyTransferService {
	void sendMoney(Long fromAccountId, Long toAccountId, Integer amount) throws FinancialException,Exception;
}
