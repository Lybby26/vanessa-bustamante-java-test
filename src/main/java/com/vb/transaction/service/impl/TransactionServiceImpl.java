package com.vb.transaction.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vb.transaction.model.FinalReport;
import com.vb.transaction.model.SumTransaction;
import com.vb.transaction.model.Transaction;
import com.vb.transaction.model.TransactionReport;
import com.vb.transaction.service.TransactionService;
import com.vb.transaction.utils.AccessToFile;
import com.vb.transaction.utils.TransactionUtils;

@Service("transactionService")
public class TransactionServiceImpl implements TransactionService {
	
	@Autowired
	private AccessToFile accessToFile;
	private static final Logger LOGGER = LoggerFactory.getLogger(TransactionServiceImpl.class);

	@Override
	public Transaction addTransaction(Transaction transaction, String userId) throws Exception {
		// Transaction id generated
		UUID transactionId = UUID.randomUUID();
		if (transaction.getDate() == null) {
		transaction.setDate(LocalDate.now());
		}
		transaction.setUser_id(userId);
		transaction.setTransaction_id("VBADD" + transactionId.toString());
		// Store data to File

		if(accessToFile.storeTransactionToFile(transaction).equals("Success")) {
		LOGGER.info(transaction.getTransaction_id() + " Transaction stored in file");
		}else {
			transaction.setDescription("ERROR: An exception occurred saving Transaccion");
			LOGGER.error("ERROR: An exception occurred saving Transaccion "+transaction.getTransaction_id() + " user id: " + userId);
		}
		return transaction;
	}

	@Override
	public List<Transaction> showTransaction(String userid, String transactionId) throws Exception {
		// Getting data from file and filtering by userid and transaction id
		List<Transaction> trbyUser = accessToFile.readFile().stream()
				.filter(t -> t.getUser_id().equals(userid) && t.getTransaction_id().equals(transactionId))
				.collect(Collectors.toList());
		return trbyUser;
	}

	@Override
	public List<Transaction> listTransactionsByUser(String userid) throws Exception {
		// Getting data from file and filtering by userid
		List<Transaction> trbyUser = accessToFile.readFile().stream().filter(t -> t.getUser_id().equals(userid))
				.collect(Collectors.toList());
		
		
		//Missing order by Date
		Collections.sort(trbyUser);

		return trbyUser;
	}

	@Override
	public List<SumTransaction> sumTransactions(String userid) throws Exception {
		List<SumTransaction> amountsum = new ArrayList<>();
		SumTransaction sumTrans = new SumTransaction();

		// Getting data from file
		List<Transaction> fileToRead = accessToFile.readFile();

		// Filtering by User
		List<Transaction> trbyUser = fileToRead.stream().filter(t -> t.getUser_id().equals(userid))
				.collect(Collectors.toList());

		// Sum amount
		BigDecimal sumA = TransactionUtils.sumAmount(trbyUser);

		sumTrans.setSumAm(sumA);
		sumTrans.setUser_id(userid);
		amountsum.add(sumTrans);
		return amountsum;
	}

	@Override
	public List<FinalReport> getTransactionReportByUser(String userid) throws Exception {

		List<FinalReport> finalReport = new ArrayList<>();
		FinalReport frepFinal = new FinalReport();
		// Get Data from file
		List<Transaction> trbyUser = accessToFile.readFile().stream().filter(t -> t.getUser_id().equals(userid))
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

		// Collections.sort(listTr);

		Map<LocalDate, List<TransactionReport>> groupByPriceMap = listTr.stream()
				.collect(Collectors.groupingBy(TransactionReport::getWeekStartDate));
		// Ordering map by weekStartDay after groupBy
		groupByPriceMap = groupByPriceMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors
				.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new));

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
			frepFinal.setUser_id(userid);
			frepFinal.setWeekAmountSum(weeklySum.toString());

			frepFinal.setWeekStartDate(transactionReport.getKey().toString());

			finalReport.add(frepFinal);
			totalAmount = totalAmount.add(weeklySum);
		}

		return finalReport;
	}

	@Override
	public Transaction getRandomTransaction() throws Exception {
		Transaction tr = new Transaction();		
		tr =accessToFile.readRandomLine();
		return tr;
	}

}
