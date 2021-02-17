package com.test.transaction.utils;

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
}
