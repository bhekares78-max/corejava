package simplebean;

public class Empbean {
	
	private int empid;
	private String empname;
	private double empsal;
	
	// SETTER METHOD 
	public void setEmpid(int id)
	{
		this.empid=id;
	}
	
	//GETTER METHOD 
	public int getEmpid()
	{
		return empid;
	}
	public void setEmpname(String name)
	{
		this.empname=name;
	}
	
	//GETTER METHOD 
	public String getEmpname()
	{
		return empname;
	}
//SETTER METHOD
	public void setEmpsal(double sal)
	{
		this.empsal=sal;
	}
	//GETTER METHOD
	public double getEmpsal()
	{
		return empsal;
	}
}
