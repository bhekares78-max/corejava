package bean;

public class BankBean {
	
	private String bId;
	private String bName;
	private String bLoc;
	
	public String getbId() {
		return bId;
	}
	public void setbId(String bId) {
		this.bId = bId;
	}
	public String getbName() {
		return bName;
	}
	public void setbName(String bName) {
		this.bName = bName;
	}
	public String getbLoc() {
		return bLoc;
	}
	public void setbLoc(String bLoc) {
		this.bLoc = bLoc;
	}
	
	@Override
	public String toString() {
		return "BankBean [bId=" + bId + ", bName=" + bName + ", bLoan=" + bLoc + "]";
	}
	
	
	
	

}
