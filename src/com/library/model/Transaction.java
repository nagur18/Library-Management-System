package com.library.model;

import java.sql.Timestamp;

public class Transaction {
	
	private int id;
	private int bookId;
	private int memberId;
	private String action;
	private Timestamp timestamp;
	public Transaction(int bookId, int memberId, String action) {
		super();
		this.bookId = bookId;
		this.memberId = memberId;
		this.action = action;
	}
	public Transaction(int id, int bookId, int memberId, String action, Timestamp timestamp) {
		super();
		this.id = id;
		this.bookId = bookId;
		this.memberId = memberId;
		this.action = action;
		this.timestamp = timestamp;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public Timestamp getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	@Override
	public String toString() {
		return "Transaction [id=" + id + ", bookId=" + bookId + ", memberId=" + memberId + ", action=" + action
				+ ", timestamp=" + timestamp + "]";
	}
	
	

}
