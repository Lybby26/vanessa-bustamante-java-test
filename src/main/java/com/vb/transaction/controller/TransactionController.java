package com.vb.transaction.controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vb.transaction.model.FinalReport;
import com.vb.transaction.model.SumTransaction;
import com.vb.transaction.model.Transaction;
import com.vb.transaction.service.TransactionService;
import com.vb.transaction.utils.TransactionUtils;

@RestController
public class TransactionController {
	
	@Autowired
	private TransactionService transactionService;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(TransactionController.class);
	

	@PostMapping("/addTransaction/add/{userId}")
	public Transaction addTransaction(@PathVariable String userId,@RequestBody Transaction transactionData) {
		Transaction tr = new Transaction();
		//TransactionService transServImpl = new TransactionServiceImpl();
		if(TransactionUtils.isValidData(transactionData, userId)) {
			try {
				tr = transactionService.addTransaction(transactionData, userId);
			} catch (Exception e) {
				e.printStackTrace();
				LOGGER.error("ERROR: TransactionController::addTransaction:" + e.getMessage());
			}

		}else {
			transactionData.setDescription("ERROR:Missing data");
		}
		return tr;
	}
	
	
	

	@GetMapping("/showTransaction/{userId}/{transactionId}")
	public List<Transaction> showTransaction(@PathVariable String userId,@PathVariable String transactionId) {
		
		List<Transaction> trList = new ArrayList<>();
		try {
			trList = transactionService.showTransaction(userId, transactionId);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("ERROR: TransactionController::showTransaction:" + e.getMessage());
		}
		
		if(trList.isEmpty()) {
			Transaction trans = new Transaction();
	        trans.setDescription("Transaction not found");
	        trList.add(trans);
		}
		
		
		return trList;
	}
	
	

	@GetMapping("/listTransactions/{userId}")
	public List <Transaction> listTransaction(@PathVariable String userId) {		

		List <Transaction> tr = new ArrayList<Transaction>();
		try {
			tr = transactionService.listTransactionsByUser(userId);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("ERROR: TransactionController::listTransaction:" + e.getMessage());
		}
		
		return tr;
	}
	
	
	
	@GetMapping("/sumTransactions/{userId}")
	public List<SumTransaction> sumTransaction(@PathVariable String userId) {
		//TransactionService transServImpl = new TransactionServiceImpl();
		List<SumTransaction> tr = new ArrayList<>();
		try {
			tr = transactionService.sumTransactions(userId);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("ERROR: TransactionController::sumTransaction:" + e.getMessage());
		}
		
		return tr;
	}
	
	
	@GetMapping("/reportService/{userId}")
	public List<FinalReport> reportService(@PathVariable String userId) {
		List<FinalReport>  tr = null;
		try {
			tr = transactionService.getTransactionReportByUser(userId);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("ERROR: TransactionController::reportService:" + e.getMessage());
		}
		
		return tr;
	}
	
	
	@GetMapping("/randomTransaction")
	public Transaction randomTransaction() {	
	Transaction tr = new Transaction();
	   try {
		tr = transactionService.getRandomTransaction();
	} catch (Exception e) {
		e.printStackTrace();
		LOGGER.error("ERROR: TransactionController::randomTransaction:" + e);
	}
	
	
		return tr;
	}
	
	
	
	@GetMapping("/error")
	public String greeting() {
		return "Error: parametros incorrectos";
	}
	

}
