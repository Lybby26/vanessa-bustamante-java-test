package com.test.transaction.model;

import java.math.BigDecimal;

public class SumTransaction {

	private String user_id;
	private BigDecimal sumAm;

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public BigDecimal getSumAm() {
		return sumAm;
	}

	public void setSumAm(BigDecimal sumAm) {
		this.sumAm = sumAm;
	}

	@Override
	public String toString() {
		return "SumTransaction [user_id=" + user_id + ", sumAm=" + sumAm + "]";
	}

	
	
	
}
