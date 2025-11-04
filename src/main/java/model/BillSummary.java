package model;

public class BillSummary {
	private String month;
	private double totalAmount;

	public BillSummary(String month, double totalAmount) {
		this.month = month;
		this.totalAmount = totalAmount;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
}

