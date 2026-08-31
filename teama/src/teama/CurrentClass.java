package teama;
import java.util.Scanner;
public class CurrentClass {

	/*
	 Variables are of 3 types:-
	 
	 ***1. Global Variable - or - Instance Variable****
	 Variables which are declared outside the method but inside the class 
	 are called as global variable
	 
	 2 Local variable:-
	 Variables which are declared inside the method but not inside the static method
	 are called as local variable
	 
	 3. Static variable
	 variables which are declared with static keyword or declared
	 inside the static methods or declared inside the main method are called as static variable
	 */
	// CURRENT CLASS is class where we actual implement the program
	// SUB CLASS 
	
	// Global variables or instance variable
	int empid;
	String empname;
	double empsal;
	
	public void setEmpDetails()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter EMP ID");
		empid=sc.nextInt();
		System.out.println("Enter EMP NAME");
		empname =sc.next();
		System.out.println("Enter EMP SALARY");
		empsal=sc.nextDouble();
		
		
	}
	public void getEmpDetails()
	{
		System.out.println("EMP ID :-"+ empid);
		System.out.println("EMP NAME :-"+ empname);
		System.out.println("EMP SALARY :-"+empsal);
	}
	
}
