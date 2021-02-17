package com.test.transaction.utils;

import java.math.BigDecimal;
import java.util.List;

import com.test.transaction.model.Transaction;

public class TransactionUtils {
	
	public static boolean isValidData(Transaction tr) {
		boolean isSuccess = false;
		if(tr.getAmount()!=null 
				&& tr.getUser_id()!= null && !tr.getUser_id().isEmpty()
				&& tr.getDescription()!= null && !tr.getDescription().isEmpty()) {
			isSuccess= true;
		}	
			return isSuccess;

     }
	
	
	
	public static BigDecimal sumAmount(List<Transaction> transactionList) {
		BigDecimal sum = new BigDecimal(0);
		for (Transaction transaction : transactionList) {
			sum = sum.add(transaction.getAmount());			
		}
		return sum;	
	}
	
}
