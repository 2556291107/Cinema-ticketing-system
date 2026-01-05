package pojo;

public class Book{
	private String bid;
	private String isbn;
	private String bname;
	private String bclass;
	private String room;
	private double price;
	
	private String author;
	private int remainder;
	
	private String tname;//≤È—Ø”√
	

	
	public Book() {
		super();
	}

		
	public String getBid() {
		return bid;
	}


	public void setBid(String bid) {
		this.bid = bid;
	}


	public String getIsbn() {
		return isbn;
	}


	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}


	public String getBname() {
		return bname;
	}


	public void setBname(String bname) {
		this.bname = bname;
	}


	public String getBclass() {
		return bclass;
	}


	public void setBclass(String bclass) {
		this.bclass = bclass;
	}


	public String getRoom() {
		return room;
	}


	public void setRoom(String room) {
		this.room = room;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public int getRemainder() {
		return remainder;
	}


	public void setRemainder(int remainder) {
		this.remainder = remainder;
	}
	public String getTname() {
		return tname;
	}


	public void setTname(String tname) {
		this.tname = tname;
	}
}
