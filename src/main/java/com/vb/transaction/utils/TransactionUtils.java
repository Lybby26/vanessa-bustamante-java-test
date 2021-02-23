package com.vb.transaction.utils;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Random;

import com.vb.transaction.model.Transaction;

public class TransactionUtils {
	
	public static boolean isValidData(Transaction tr, String userId) {
		boolean isSuccess = false;
		if(tr!=null && tr.getAmount()!=null 
				&& userId != null && !userId.isEmpty()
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
	
	
	
	public static LocalDate getWeekStartDate(LocalDate date) {
		LocalDate startWeek = null;
		if (date != null) {
			startWeek = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.FRIDAY));
			LocalDate firstDayM = date.with(TemporalAdjusters.firstDayOfMonth());
			LocalDate lastDayM = date.with(TemporalAdjusters.lastDayOfMonth());

			if (!startWeek.isAfter(firstDayM) || !startWeek.isBefore(lastDayM)) {

				if (startWeek.isBefore(lastDayM)) {
					startWeek = firstDayM;
				}

			}
		}
		return startWeek;	
	}
	
	
	public static LocalDate getWeekEndDate(LocalDate date) {

		LocalDate finishWeek = null;
		if (date != null) {
			finishWeek = date.with(TemporalAdjusters.nextOrSame(DayOfWeek.THURSDAY));

			LocalDate firstDayM = date.with(TemporalAdjusters.firstDayOfMonth());
			LocalDate lastDayM = date.with(TemporalAdjusters.lastDayOfMonth());

			if (!finishWeek.isAfter(firstDayM) || !finishWeek.isBefore(lastDayM)) {
				if (finishWeek.isAfter(lastDayM)) {
					finishWeek = lastDayM;
				}

			}
		}
		return finishWeek;
		
	}
	
	
	public static int getRandomLine(int min, int max){
	    Random random = new Random();
	    return random.ints(min,(max)).findFirst().getAsInt();
	}
	
	
	public static String getFormattedLine(Transaction tr) {
	return 	tr.getTransaction_id() + "," + tr.getUser_id() + "," + tr.getDate()
		+ ","+tr.getDescription() + ","+ tr.getAmount() +System.getProperty("line.separator");
	}
	
}
