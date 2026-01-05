package pojo;

public class UserPara {
	 private  String uname;
	 private  String upass;
	 private  String uaddress;
	 private  String phone;
	 private  String gender;
	 private  String did;
	 private String tconame;
	 private String hobby;
	 private int pageno;
	 
	public int getPageno() {
		return pageno;
	}


	public void setPageno(int pageno) {
		this.pageno = pageno;
	}


	public UserPara() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public UserPara(String uname, String upass, String uaddress, String phone, String gender, String did,
			String tconame, String hobby) {
		super();
		this.uname = uname;
		this.upass = upass;
		this.uaddress = uaddress;
		this.phone = phone;
		this.gender = gender;
		this.did = did;
		this.tconame = tconame;
		this.hobby = hobby;
	}


	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getUpass() {
		return upass;
	}
	public void setUpass(String upass) {
		this.upass = upass;
	}
	public String getUaddress() {
		return uaddress;
	}
	public void setUaddress(String uaddress) {
		this.uaddress = uaddress;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDid() {
		return did;
	}
	public void setDid(String did) {
		this.did = did;
	}
	public String getTconame() {
		return tconame;
	}
	public void setTconame(String tconame) {
		this.tconame = tconame;
	}
	public String getHobby() {
		return hobby;
	}
	public void setHobby(String hobby) {
		this.hobby = hobby;
	}
	 
	 
}
