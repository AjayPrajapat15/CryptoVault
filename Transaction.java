package com.univ.pojo;

import java.sql.Timestamp;

public class Transaction {

	 private int id;
	    private int userid;
	    private int cryptoid;
	    private String type;
	    private double quantity;
	    private double price;
	    private double amount;
	    private Timestamp date;

	    private String coinname;
	    private String username;
		public Transaction() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Transaction(int id, int userid, int cryptoid, String type, double quantity, double price, double amount,
				Timestamp date, String coinname, String username) {
			super();
			this.id = id;
			this.userid = userid;
			this.cryptoid = cryptoid;
			this.type = type;
			this.quantity = quantity;
			this.price = price;
			this.amount = amount;
			this.date = date;
			this.coinname = coinname;
			this.username = username;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public int getUserid() {
			return userid;
		}
		public void setUserid(int userid) {
			this.userid = userid;
		}
		public int getCryptoid() {
			return cryptoid;
		}
		public void setCryptoid(int cryptoid) {
			this.cryptoid = cryptoid;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public double getQuantity() {
			return quantity;
		}
		public void setQuantity(double quantity) {
			this.quantity = quantity;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public double getAmount() {
			return amount;
		}
		public void setAmount(double amount) {
			this.amount = amount;
		}
		public Timestamp getDate() {
			return date;
		}
		public void setDate(Timestamp date) {
			this.date = date;
		}
		public String getCoinname() {
			return coinname;
		}
		public void setCoinname(String coinname) {
			this.coinname = coinname;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		@Override
		public String toString() {
			return "Transaction [id=" + id + ", userid=" + userid + ", cryptoid=" + cryptoid + ", type=" + type
					+ ", quantity=" + quantity + ", price=" + price + ", amount=" + amount + ", date=" + date
					+ ", coinname=" + coinname + ", username=" + username + "]";
		}
	    
	    
}