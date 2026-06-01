package com.univ.pojo;

public class Wallet {
	private int id;
	private int userid;
	private String coinname;
	private String coinsymbol;
	public Wallet() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Wallet(int id, int userid, String coinname, String coinsymbol) {
		super();
		this.id = id;
		this.userid = userid;
		this.coinname = coinname;
		this.coinsymbol = coinsymbol;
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
	public String getCoinname() {
		return coinname;
	}
	public void setCoinname(String coinname) {
		this.coinname = coinname;
	}
	public String getCoinsymbol() {
		return coinsymbol;
	}
	public void setCoinsymbol(String coinsymbol) {
		this.coinsymbol = coinsymbol;
	}
	@Override
	public String toString() {
		return "Wallet [id=" + id + ", userid=" + userid + ", coinname=" + coinname + ", coinsymbol=" + coinsymbol
				+ "]";
	}
	
	

}
