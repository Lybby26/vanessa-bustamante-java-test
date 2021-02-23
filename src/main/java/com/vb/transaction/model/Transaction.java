package com.vb.transaction.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction implements Comparable<Transaction>{
	
	private  String transaction_id;
	private  BigDecimal amount;
	private  String description;
	private  LocalDate date;
	private  String user_id;
	
	
	public Transaction() {
		this.date = null;  
		this.transaction_id = "";
		this.amount = new BigDecimal(0);
		this.description = "";
		this.user_id = "";
	}
	
	public Transaction(String transaction_id, BigDecimal amount, String description,  LocalDate date, String user_id) {
		//super();
		this.transaction_id = transaction_id;
		this.amount = amount;
		this.description = description;
		this.date = date;
		this.user_id = user_id;
	}

	public String getTransaction_id() {
		return transaction_id;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public String getDescription() {
		return description;
	}

	public LocalDate getDate() {
		return date;
	}

	public String getUser_id() {
		return user_id;
	}

	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
	}

	public void setAmount(BigDecimal d) {
		this.amount = d;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	@Override
	public String toString() {
		return "Transaction [transaction_id=" + transaction_id + ", amount=" + amount + ", description=" + description
				+ ", date=" + date + ", user_id=" + user_id + "]";
	}

	@Override
	public int compareTo(Transaction o) {
		if (date!= null && o.date != null) {
			return date.compareTo(o.date);
		} else {
			return -1;
		}
	}

}
