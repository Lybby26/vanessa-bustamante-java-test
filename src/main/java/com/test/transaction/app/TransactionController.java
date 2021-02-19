package com.test.transaction.app;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
	
	private static final Logger LOGGER = LoggerFactory.getLogger(TransactionController.class);
	

	@PostMapping("/addTransaction/add/{userId}")
	public Transaction addTransaction(@PathVariable String userId,@RequestBody Transaction transactionData) {
		Transaction tr = new Transaction();
		TransactionService transServImpl = new TransactionServiceImpl();
		if(TransactionUtils.isValidData(transactionData, userId)) {
			try {
				tr = transServImpl.addTransaction(transactionData, userId);
			} catch (Exception e) {

				LOGGER.error("ERROR: TransactionController::addTransaction:" + e.getMessage());
			}

		}else {
			transactionData.setDescription("ERROR:Missing data");
		}
		return tr;
	}
	
	
	

	@GetMapping("/showTransaction/{userId}/{transactionId}")
	public List<Transaction> showTransaction(@PathVariable String userId,@PathVariable String transactionId) {
		TransactionService transServImpl = new TransactionServiceImpl();
		List<Transaction> trList = new ArrayList<>();
		try {
			trList = transServImpl.showTransaction(userId, transactionId);
		} catch (Exception e) {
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
		TransactionService transServImpl = new TransactionServiceImpl();
		List <Transaction> tr = new ArrayList<Transaction>();
		try {
			tr = transServImpl.listTransactionsByUser(userId);
		} catch (Exception e) {
			LOGGER.error("ERROR: TransactionController::listTransaction:" + e.getMessage());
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
			LOGGER.error("ERROR: TransactionController::sumTransaction:" + e.getMessage());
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
			LOGGER.error("ERROR: TransactionController::reportService:" + e.getMessage());
		}
		
		return tr;
	}
	
	
	@GetMapping("/randomTransaction")
	public Transaction randomTransaction() {	
	TransactionService transServImpl = new TransactionServiceImpl();
	Transaction tr = new Transaction();
	   try {
		tr = transServImpl.getRandomTransaction();
	} catch (Exception e) {
		LOGGER.error("ERROR: TransactionController::randomTransaction:" + e);
	}
	
	
		return tr;
	}
	
	
	
	@GetMapping("/error")
	public String greeting() {
		return "Error: parametros incorrectos";
	}
	

}
