package simplebean;

public class Mainclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Empbean e= new Empbean();
		e.setEmpid(101);
		e.setEmpname("Saurabh");
		e.setEmpsal(20000.32);

		System.out.println("Emp id:-" +e.getEmpid());
		System.out.println("Emp name:-" +e.getEmpname());
		System.out.println("Emp sal:-" +e.getEmpsal());
	}

}
