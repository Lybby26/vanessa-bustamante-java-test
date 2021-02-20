package com.test.transaction.model;

public class FinalReport {

	private String user_id;
	private String weekStartDate;
	private String weekFinishDate;
	private int quantity;
	private String weekAmountSum;
	private String totalAmount;

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getWeekStartDate() {
		return weekStartDate;
	}

	public void setWeekStartDate(String weekStartDate) {
		this.weekStartDate = weekStartDate;
	}

	public String getWeekFinishDate() {
		return weekFinishDate;
	}

	public void setWeekFinishDate(String weekFinishDate) {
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

	@Override
	public String toString() {
		return "FinalReport [user_id=" + user_id + ", weekStartDate=" + weekStartDate + ", weekFinishDate="
				+ weekFinishDate + ", quantity=" + quantity + ", weekAmountSum=" + weekAmountSum + ", totalAmount="
				+ totalAmount + "]";
	}

	
	
}
