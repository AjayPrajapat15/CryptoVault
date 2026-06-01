package com.univ.pojo;

public class Crypto {
	private int id;
	private String coinname;
	private String symbol;
	private double price;
	public Crypto() {
		super();
		
	}
	public Crypto(int id, String coinname, String symbol, double price) {
		super();
		this.id = id;
		this.coinname = coinname;
		this.symbol = symbol;
		this.price = price;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Crypto [id=" + id + ", coinname=" + coinname + ", symbol=" + symbol + ", price=" + price + "]";
	}
	
	

}
