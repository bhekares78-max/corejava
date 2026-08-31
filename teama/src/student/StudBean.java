package student;

public class StudBean {

private int Studrollno;
private String Studname;
private double Studfees;

  public void setStudrollno(int rollno)
  {
	  this.Studrollno=rollno;
  }
  public int getStudrollno()
  {
	  return Studrollno;
	  
  }
  public void setStudname(String name)
  {
	  this.Studname= name;
  }
  public String getStudname()
  {
  return Studname;
  }
  public void setStudfees(double fees)
  {
	  this.Studfees= fees;
  }
  public double getStudfees()
  {
	  return Studfees;
  }
}


