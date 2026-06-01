package com.univ.pojo;

public class Portfolio {
	
	private int id;
	private int userid;
	private int cryptoid;
	private double quantity;
	private double avgprice;
	
	private String coinname;
	private String symbol;
	private double currentprice;
	public Portfolio() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Portfolio(int id, int userid, int cryptoid, double quantity, double avgprice, String coinname, String symbol,
			double currentprice) {
		super();
		this.id = id;
		this.userid = userid;
		this.cryptoid = cryptoid;
		this.quantity = quantity;
		this.avgprice = avgprice;
		this.coinname = coinname;
		this.symbol = symbol;
		this.currentprice = currentprice;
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
	public double getQuantity() {
		return quantity;
	}
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	public double getAvgprice() {
		return avgprice;
	}
	public void setAvgprice(double avgprice) {
		this.avgprice = avgprice;
	}
	public String getCoinname() {
		return coinname;
	}
	public void setCoinname(String coinname) {
		this.coinname = coinname;
	}
	public String getSymbol() {
		return symbol;
	}
	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}
	public double getCurrentprice() {
		return currentprice;
	}
	public void setCurrentprice(double currentprice) {
		this.currentprice = currentprice;
	}
	@Override
	public String toString() {
		return "Portfolio [id=" + id + ", userid=" + userid + ", cryptoid=" + cryptoid + ", quantity=" + quantity
				+ ", avgprice=" + avgprice + ", coinname=" + coinname + ", symbol=" + symbol + ", currentprice="
				+ currentprice + "]";
	}
	
	

}
