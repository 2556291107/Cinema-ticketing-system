package pojo;

public class BookType {

	String tcode;
	String tname;
	
	
	public BookType() {
		super();
	}


	public BookType(String tcode, String tname) {
		super();
		this.tcode = tcode;
		this.tname = tname;
	}


	public String getTcode() {
		return tcode;
	}


	public void setTcode(String tcode) {
		this.tcode = tcode;
	}


	public String getTname() {
		return tname;
	}


	public void setTname(String tname) {
		this.tname = tname;
	}

	
}
