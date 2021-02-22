package com.vb.transaction.controller;


import static org.assertj.core.api.Assertions.assertThat;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.vb.transaction.model.FinalReport;
import com.vb.transaction.model.SumTransaction;
import com.vb.transaction.model.Transaction;
import com.vb.transaction.model.TransactionReport;
import com.vb.transaction.service.TransactionService;
import com.vb.transaction.utils.TransactionUtils;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest

class TestTransactionControllerTest {
	
	
	@MockBean
    private TransactionService transactionService;

   
   
	public static Transaction tr = new Transaction();	
	public static TransactionReport trRep = new TransactionReport();	
	public static List<SumTransaction> amountsum = new ArrayList<>();
	public static List<FinalReport> finalReport = new ArrayList<>();
	public static List<Transaction> trList = new ArrayList<Transaction>();
	
	 
	 
	@BeforeAll
	 public void setUp() throws Exception{
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12701");				
				tr.setDescription("Transaction stored for user 366");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-02-03"));
				tr.setAmount(new BigDecimal(20));				
				trList.add(tr);	
				
				
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12702");
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-01-01"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12703");
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-02-15"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12704");	
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-02-13"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12705");
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-02-01"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12706");
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-01-26"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12707");
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-01-28"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12708");
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-02-15"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12709");
				tr.setDescription("Transaction");
				tr.setUser_id("366");	
				tr.setDate(LocalDate.parse("2021-02-14"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				
				tr = new Transaction();
				tr.setDate(LocalDate.now());
				tr.setTransaction_id("VBADD97416f22-2437-4c28-83cc-69fee7a12700");
				tr.setDescription("Transaction stored for user 123");
				tr.setUser_id("123");	
				tr.setDate(LocalDate.parse("2021-02-14"));
				tr.setAmount(new BigDecimal(20));						
				trList.add(tr);	
				
				
				
				
				FinalReport frepFinal = new FinalReport();
				frepFinal.setQuantity(1);
				frepFinal.setTotalAmount("125");
				finalReport.add(frepFinal);
							
				
				
				SumTransaction sumTrans = new SumTransaction();
				sumTrans.setSumAm(new BigDecimal(180));
				sumTrans.setUser_id("366");
				amountsum.add(sumTrans);
				
	
	}

	

	@Test
	public void addTransaction() throws Exception {
		Mockito.when(transactionService.addTransaction(tr, "123")).thenReturn(tr);
		
		Transaction trans = new Transaction();
		String userid = "123";
			trans = transactionService.addTransaction(tr, userid);	
		 assertThat(trans.getDescription()).isEqualTo("Transaction stored for user 123");

	}
	
	@Test
	public void addTransaction_fails() throws Exception {
		tr.setDescription("ERROR");
		Mockito.when(transactionService.addTransaction(tr, "123")).thenReturn(tr);
		Transaction trans = new Transaction();
		String userid = "123";
			trans = transactionService.addTransaction(tr, userid);	
		 assertThat(trans.getDescription()).isEqualTo("ERROR");

	}
	
	
	

	@Test
	public void showTransaction() throws Exception {
		Mockito.when(transactionService.showTransaction("123", "VBADD97416f22-2437-4c28-83cc-69fee7a12700")).thenReturn(trList);
		
		String userid = "366";
		String transactionId ="VBADD97416f22-2437-4c28-83cc-69fee7a12709";
		
		List<Transaction> trList = new ArrayList<>();

			trList = transactionService.showTransaction(userid, transactionId);
		
		
		if(trList.isEmpty()) {
			Transaction trans = new Transaction();
	        trans.setDescription("Transaction not found");
	        trList.add(trans);
		}
		
		Assertions.assertNotNull(trList);
		
	}
	
	

	@Test
	public void listTransaction() throws Exception {	
		Mockito.when(transactionService.listTransactionsByUser("123")).thenReturn(trList);
		String userid = "123";
		List <Transaction> listTransaction = new ArrayList<Transaction>();

		listTransaction = transactionService.listTransactionsByUser(userid);
			Assertions.assertNotNull(listTransaction);
	}
	
	
	
	@Test
	public void sumTransaction() throws Exception {
		Mockito.when(transactionService.sumTransactions("123")).thenReturn(amountsum);
		String userid = "123";
		List<SumTransaction> trSum = transactionService.sumTransactions(userid);
		
		Assertions.assertNotNull(trSum);
	
	}
	
	
	@Test
	public void reportService() throws Exception {
		Mockito.when(transactionService.getTransactionReportByUser("366")).thenReturn(finalReport);
		String userid = "123";
		List<FinalReport>  finalReportList  = transactionService.getTransactionReportByUser(userid);
			Assertions.assertNotNull(finalReportList);
		
	
	}
	
	
	@Test
	public void  randomTransaction() throws Exception {	
		Mockito.when(transactionService.getRandomTransaction()).thenReturn(tr);
		
	Transaction trRandom  = transactionService.getRandomTransaction();
	
	Assertions.assertNotNull(trRandom);

	}
	
	


	@Test
	public void showTransaction_srv() throws Exception  {
		
		
		String userid = "123";
		String transactionId ="VBADD97416f22-2437-4c28-83cc-69fee7a12700";
		
		List<Transaction> trbyUser = trList.stream()
				.filter(t -> t.getUser_id().equals(userid) && t.getTransaction_id().equals(transactionId))
				.collect(Collectors.toList());
		
		System.out.println("######SHOW TRANSACTION#####");
		trbyUser.forEach(trU-> System.out.println(trU));
	}

	@Test
	public void listTransactionsByUser_srv() {
		String userid = "366";
		// Getting data from file and filtering by userid
		List<Transaction> trbyUser = trList.stream().filter(t -> t.getUser_id().equals(userid))
				.collect(Collectors.toList());
		
		Collections.sort(trbyUser);
		System.out.println("######LIST TRANSACTION#####");
		trbyUser.forEach(t -> System.out.println(t));

	}

	@Test
	public void sumTransactions_srv() {
		String userid = "366";
		List<SumTransaction> amountsum = new ArrayList<>();
		SumTransaction sumTrans = new SumTransaction();

		// Getting data from file
		List<Transaction> fileToRead = trList;

		// Filtering by User
		List<Transaction> trbyUser = fileToRead.stream().filter(t -> t.getUser_id().equals(userid))
				.collect(Collectors.toList());

		// Sum amount
		BigDecimal sumA = TransactionUtils.sumAmount(trbyUser);

		sumTrans.setSumAm(sumA);
		sumTrans.setUser_id(userid);
		amountsum.add(sumTrans);
		
		 System.out.println("######SUM TRANSACTION#####");
		 amountsum.forEach(asum-> System.out.println(asum));

	}

	@Test
	public void getTransactionReportByUser_srv() {
		
		List<FinalReport> finalReport = new ArrayList<>();
		FinalReport frepFinal = new FinalReport();
		// Get Data from file
		List<Transaction> trbyUser = trList.stream().filter(t -> t.getUser_id().equals("366"))
				.collect(Collectors.toList());

		List<TransactionReport> listTr = new ArrayList<>();
		TransactionReport trR = null;
		// population end and start week to group by
		for (Transaction transaction : trbyUser) {
			trR = new TransactionReport();
			trR.setUser_id(transaction.getUser_id());
			trR.setAmount(transaction.getAmount());
			trR.setWeekStartDate(TransactionUtils.getWeekStartDate(transaction.getDate()));
			trR.setWeekFinishDate(TransactionUtils.getWeekEndDate(transaction.getDate()));
			listTr.add(trR);
		}


		Map<LocalDate, List<TransactionReport>> groupByPriceMap = listTr.stream()
				.collect(Collectors.groupingBy(TransactionReport::getWeekStartDate, TreeMap::new, Collectors.toList()));
		
		
		// Ordering map by weekStartDay after groupBy
		/*groupByPriceMap = groupByPriceMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors
				.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new));*/

		BigDecimal totalAmount = new BigDecimal(0);

		for (Entry<LocalDate, List<TransactionReport>> transactionReport : groupByPriceMap.entrySet()) {
			List<TransactionReport> v = transactionReport.getValue();

			BigDecimal weeklySum = new BigDecimal(0);
			int q = 0;
			frepFinal = new FinalReport();
			for (TransactionReport tr : v) {
				q++;
				weeklySum = weeklySum.add(tr.getAmount());
				frepFinal.setWeekFinishDate(tr.getWeekFinishDate().toString());

			}

			frepFinal.setQuantity(q);
			frepFinal.setTotalAmount(totalAmount.toString());
			frepFinal.setUser_id("366");
			frepFinal.setWeekAmountSum(weeklySum.toString());

			frepFinal.setWeekStartDate(transactionReport.getKey().toString());

			finalReport.add(frepFinal);
			totalAmount = totalAmount.add(weeklySum);
		}
         System.out.println("######TRANSACTIONS REPORT SERVICE#####");
		 finalReport.forEach(r -> System.out.println(r.toString()));


	}
	
	@Test
	public void getRandomTransaction_srv(){
		Transaction tr = new Transaction();		
		
		int lines = trList.size();
		int randomNumber = TransactionUtils.getRandomLine(0, lines);

		 tr = trList.get(randomNumber);
		
		System.out.println("###### RANDOM SINGLE TRANSACTION#####");
		System.out.println(tr);
	}

}
