package com.test.transaction.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.transaction.model.Transaction;
import com.test.transaction.utils.TransactionUtils;

@RestController
public class TransactionController {
	

	@PostMapping("/addTransaction/add/{userId}")
	public Transaction addTransaction(@PathVariable String userId,@RequestBody Transaction transactionData) {
		//Transaction tr = new Transaction();
		if(TransactionUtils.isValidData(transactionData)) {
		UUID transactionId = UUID.randomUUID();
		transactionData.setDate(LocalDate.now());
		transactionData.setTransaction_id("VBADD" + transactionId.toString());

		}else {
			transactionData.setDescription("ERROR:Missing data");
		}
		return transactionData;
	}
	
	
	

	@GetMapping("/showTransaction/{userId}/{transactionId}")
	public List<Transaction> showTransaction(@PathVariable String userId,@PathVariable String transactionId) {
		List<Transaction> tr = new ArrayList<>();

		return tr;
	}
	
	

	@GetMapping("/listTransactions/{userId}")
	public List <Transaction> listTransaction(@PathVariable String userId) {		
		List <Transaction> tr = new ArrayList<Transaction>();

		
		return tr;
	}
	
	
	
	@GetMapping("/sumTransactions/{userId}")
	public List<Transaction> sumTransaction(@PathVariable String userId) {
		List<Transaction> tr = new ArrayList<>();
	
		return tr;
	}
	
	
	@GetMapping("/reportService/{userId}")
	public List<Transaction> reportService(@PathVariable String userId) {		
		List<Transaction>  tr = null;
		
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
