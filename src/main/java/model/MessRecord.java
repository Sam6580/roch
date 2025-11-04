package model;

public class MessRecord {
	private int studentId;
	private String month;
	private double amount;

	public MessRecord(int studentId, String month, double amount) {
		this.studentId = studentId;
		this.month = month;
		this.amount = amount;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
}

