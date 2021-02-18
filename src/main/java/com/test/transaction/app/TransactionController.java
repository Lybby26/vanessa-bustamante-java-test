package com.test.transaction.app;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.transaction.model.FinalReport;
import com.test.transaction.model.SumTransaction;
import com.test.transaction.model.Transaction;
import com.test.transaction.service.TransactionService;
import com.test.transaction.service.impl.TransactionServiceImpl;
import com.test.transaction.utils.TransactionUtils;

@RestController
public class TransactionController {
	

	@PostMapping("/addTransaction/add/{userId}")
	public Transaction addTransaction(@PathVariable String userId,@RequestBody Transaction transactionData) {
		Transaction tr = new Transaction();
		TransactionService transServImpl = new TransactionServiceImpl();
		if(TransactionUtils.isValidData(transactionData)) {
			try {
				tr = transServImpl.addTransaction(transactionData);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}else {
			transactionData.setDescription("ERROR:Missing data");
		}
		return tr;
	}
	
	
	

	@GetMapping("/showTransaction/{userId}/{transactionId}")
	public List<Transaction> showTransaction(@PathVariable String userId,@PathVariable String transactionId) {
		TransactionService transServImpl = new TransactionServiceImpl();
		List<Transaction> tr = new ArrayList<>();
		try {
			tr = transServImpl.showTransaction(userId, transactionId);
		} catch (Exception e) {

			e.printStackTrace();
		}
		
		return tr;
	}
	
	

	@GetMapping("/listTransactions/{userId}")
	public List <Transaction> listTransaction(@PathVariable String userId) {		
		TransactionService transServImpl = new TransactionServiceImpl();
		List <Transaction> tr = new ArrayList<Transaction>();
		try {
			tr = transServImpl.listTransactionsByUser(userId);
		} catch (Exception e) {

			e.printStackTrace();
		}
		
		return tr;
	}
	
	
	
	@GetMapping("/sumTransactions/{userId}")
	public List<SumTransaction> sumTransaction(@PathVariable String userId) {
		TransactionService transServImpl = new TransactionServiceImpl();
		List<SumTransaction> tr = new ArrayList<>();
		try {
			tr = transServImpl.sumTransactions(userId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return tr;
	}
	
	
	@GetMapping("/reportService/{userId}")
	public List<FinalReport> reportService(@PathVariable String userId) {
		TransactionService transServImpl = new TransactionServiceImpl();
		List<FinalReport>  tr = null;
		try {
			tr = transServImpl.getTransactionReportByUser(userId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return tr;
	}
	
	
	@GetMapping("/random_transaction")
	public Transaction randomTransaction() {		
		
		return new Transaction();
	}
	
	
	
	@GetMapping("/error")
	public String greeting() {
		return "Error: parametros incorrectos";
	}
	

}
