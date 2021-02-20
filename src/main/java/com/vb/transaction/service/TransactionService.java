package com.vb.transaction.service;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.vb.transaction.model.FinalReport;
import com.vb.transaction.model.SumTransaction;
import com.vb.transaction.model.Transaction;

@Repository
public interface TransactionService {
	
	Transaction addTransaction(Transaction transaction, String userId) throws Exception;
	List<Transaction> showTransaction(String userid, String transactionId) throws Exception;	
	List<Transaction> listTransactionsByUser(String userid) throws Exception;
	List<SumTransaction>sumTransactions(String userid) throws Exception;
	List<FinalReport> getTransactionReportByUser(String userid) throws Exception;
	Transaction getRandomTransaction() throws Exception;

}
