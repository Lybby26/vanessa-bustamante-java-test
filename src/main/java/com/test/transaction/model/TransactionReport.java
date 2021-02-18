package com.test.transaction.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransactionReport {
	
	private String user_id;
	private LocalDate weekStartDate;
	private LocalDate weekFinishDate;
	private  BigDecimal amount;
	private int quantity;
	private String weekAmountSum;
	private String totalAmount;
	
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public LocalDate getWeekStartDate() {
		return weekStartDate;
	}
	public void setWeekStartDate(LocalDate weekStartDate) {
		this.weekStartDate = weekStartDate;
	}
	public LocalDate getWeekFinishDate() {
		return weekFinishDate;
	}
	public void setWeekFinishDate(LocalDate weekFinishDate) {
		this.weekFinishDate = weekFinishDate;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getWeekAmountSum() {
		return weekAmountSum;
	}
	public void setWeekAmountSum(String weekAmountSum) {
		this.weekAmountSum = weekAmountSum;
	}
	public String getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "TransactionReport [user_id=" + user_id + ", weekStartDate=" + weekStartDate + ", weekFinishDate="
				+ weekFinishDate + ", amount=" + amount + ", quantity=" + quantity + ", weekAmountSum=" + weekAmountSum
				+ ", totalAmount=" + totalAmount + "]";
	}


}
