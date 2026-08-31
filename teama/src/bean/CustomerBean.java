package bean;

public class CustomerBean {

	private String CId;
	private String CName;
	private double Cbal;
	private BankBean bb;
	public String getCId() {
		return CId;
	}
	public void setCId(String cId) {
		CId = cId;
	}
	public String getCName() {
		return CName;
	}
	public void setCName(String cName) {
		CName = cName;
	}
	public double getCbal() {
		return Cbal;
	}
	public void setCbal(double cbal) {
		Cbal = cbal;
	}
	public BankBean getBb() {
		return bb;
	}
	public void setBb(BankBean bb) {
		this.bb = bb;
	}
	
	
	
	
}
