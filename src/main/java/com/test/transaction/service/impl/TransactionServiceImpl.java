package com.test.transaction.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.test.transaction.model.Transaction;
import com.test.transaction.service.TransactionService;
import com.test.transaction.utils.AccessToFile;
import com.test.transaction.utils.TransactionUtils;

public class TransactionServiceImpl implements TransactionService{

	@Override
	public Transaction addTransaction(Transaction transaction) throws Exception {
		//Transaction id generated
		UUID transactionId = UUID.randomUUID();
		transaction.setDate(LocalDate.now());
		transaction.setTransaction_id("VBADD" +transactionId.toString());
		//Store data to File
	    AccessToFile.storeToFile(transaction);
		return transaction;
	}

	@Override
	public List<Transaction> showTransaction(String userid, String transactionId) throws Exception {
		//Getting data from file and filtering by userid and transaction id
		  List<Transaction>   trbyUser = AccessToFile.readFile().stream()
				  .filter(t -> t.getUser_id().equals(userid) &&  t.getTransaction_id().equals(transactionId))
				  .collect(Collectors.toList());
	 return  trbyUser; 	 
	}

	@Override
	public List<Transaction> listTransactionsByUser(String userid) throws Exception {
		  //Getting data from file and filtering by userid
		  List<Transaction>  trbyUser = AccessToFile.readFile().stream()
				  .filter(t -> t.getUser_id().equals(userid))
				  .collect(Collectors.toList());	 
		    
		return trbyUser;
	}

	@Override
	public List<Transaction> sumTransactions(String userid) throws Exception {
		
		
		//Getting data from file
		List<Transaction>  fileToRead = AccessToFile.readFile();
		
		//Filtering by User
		 List<Transaction>  trbyUser = fileToRead.stream()
				  .filter(t -> t.getUser_id().equals(userid))
				  .collect(Collectors.toList());
		 
		 //Sum amount
		  BigDecimal sumA = TransactionUtils.sumAmount(trbyUser);
	
		  return trbyUser;
	}

	@Override
	public List<Transaction> getTransactionReportByUser(String userid) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Transaction getRandomTransaction() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
