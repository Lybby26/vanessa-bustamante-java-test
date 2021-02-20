package com.test.transaction.utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.test.transaction.model.Transaction;



@Repository
public interface AccessToFile {
	

	public  List<Transaction> readFile() throws FileNotFoundException, IOException;
	public  String storeTransactionToFile(Transaction trans);
	public  Transaction readRandomLine() throws IOException ;

}
