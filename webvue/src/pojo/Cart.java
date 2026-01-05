package pojo;

import java.sql.Timestamp;

public class Cart {
	private int cid;
	private int uid;
	private String bid;
	private Timestamp intime;
	
	//≤È—Ø”√
	private String bname;
	private String price;
	private String author;
	private String tname;
	private int remainder;
	
	
	public Cart() {
		super();
		// TODO Auto-generated constructor stub
	}


	public int getCid() {
		return cid;
	}


	public void setCid(int cid) {
		this.cid = cid;
	}


	public int getUid() {
		return uid;
	}


	public void setUid(int uid) {
		this.uid = uid;
	}


	public String getBid() {
		return bid;
	}


	public void setBid(String bid) {
		this.bid = bid;
	}

	public Timestamp getIntime() {
		return intime;
	}

	public void setIntime(Timestamp intime) {
		this.intime = intime;
	}


	public String getBname() {
		return bname;
	}


	public void setBname(String bname) {
		this.bname = bname;
	}


	public String getPrice() {
		return price;
	}


	public void setPrice(String price) {
		this.price = price;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public String getTname() {
		return tname;
	}


	public void setTname(String tname) {
		this.tname = tname;
	}


	public int getRemainder() {
		return remainder;
	}


	public void setRemainder(int remainder) {
		this.remainder = remainder;
	}

	
}
