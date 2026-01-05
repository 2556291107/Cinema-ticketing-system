package pojo;

public class User {
	 private  int uid;
	 private  String uname;
	 private  String upass;
	 private  String uaddress;
	 private  String phone;
	 private  String gender;
	 private  String did;
	 private String tconame;
	 private String hobby;
	 private String dname;
	 private String[] hobbys;
	 
	 
	
	public String[] getHobbys() {
		return hobbys;
	}
	public void setHobbys(String[] hobbys) {
		this.hobbys = hobbys;
	}
	public User(int uid, String uname, String upass, String uaddress, String phone, String gender, String did,
			String tconame, String hobby) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.upass = upass;
		this.uaddress = uaddress;
		this.phone = phone;
		this.gender = gender;
		this.did = did;
		this.tconame = tconame;
		this.hobby = hobby;
	}
	public User(String uname, String upass, String uaddress, String phone, String gender, String did, String tconame,
			String hobby) {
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
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getUid() {
		return uid;
	}
	public void setUid(int uid) {
		this.uid = uid;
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
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	
}
