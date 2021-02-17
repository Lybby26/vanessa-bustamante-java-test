package com.test.transaction.service;

import java.util.List;

import com.test.transaction.model.Transaction;

public interface TransactionService {
	
	Transaction addTransaction(Transaction transaction) throws Exception;
	List<Transaction> showTransaction(String userid, String transactionId) throws Exception;	
	List<Transaction> listTransactionsByUser(String userid) throws Exception;
	List<Transaction>sumTransactions(String userid) throws Exception;
	List<Transaction> getTransactionReportByUser(String userid) throws Exception;
	Transaction getRandomTransaction() throws Exception;

}
