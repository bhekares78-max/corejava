package bean;

public class AccountBean {
	
	private String AId;
	private String AName;
	private BankBean bb;
	public String getAId() {
		return AId;
	}
	public void setAId(String aId) {
		AId = aId;
	}
	public String getAName() {
		return AName;
	}
	public void setAName(String aName) {
		AName = aName;
	}
	public BankBean getBb() {
		return bb;
	}
	public void setBb(BankBean bb) {
		this.bb = bb;
	}
	
	
}
