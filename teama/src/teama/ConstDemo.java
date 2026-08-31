package teama;

public class ConstDemo {
	// Constructor name should be same as that of class name
	// Constructor does not have any return statement
	
	// constructor are two types:-
	//1. DEAFAULT CONSTRUCTOR
	//2. PARAMETERIZED CONSTUCTOR
	
	ConstDemo(int a ,int b)
	{
		
		System.out.println("Addition is " +(a+b));
		
	}
	public void sub()
	{
		int a=50 , b=20;
		System.out.println("Subtraction is " +(a-b));
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        ConstDemo c= new ConstDemo(20 ,10);
        c.sub();
	}

}
