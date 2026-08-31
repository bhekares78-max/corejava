package bean;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		BankBean b = new BankBean();
		System.out.println("Enter Bank ID");
		b.setbId(sc.next());
		sc.nextLine();
		
		System.out.println("Enetr Bank Name");
		b.setbName(sc.nextLine());
		System.out.println("Enetr Bank Location");
		b.setbLoc(sc.nextLine());
		
		System.out.println("Bank Id:- "+b.getbId());
		System.out.println("Bank Name :-"+b.getbName());
		System.out.println("Bank Location"+b.getbLoc());
		
		AccountBean a=new AccountBean();
		System.out.println("Enter Account Id ");
		a.setAId(sc.next());
		sc.nextLine();
		System.out.println("Enetr Account Name");
		a.setAName(sc.nextLine());
		a.setBb(b);
		
		System.out.println("Account Id is  :-"+a.getAId());
		System.out.println("Account Name is :-"+a.getAName());
		System.out.println(a.getBb());
		
		
		CustomerBean c=new CustomerBean();
		System.out.println("Enter Customer Id");
		c.setCId(sc.next());
		sc.nextLine();
		System.out.println("Enetr Customer Name");
		c.setCName(sc.nextLine());
		System.out.println("Bank balance is");
		c.setCbal(sc.nextDouble());
		c.setBb(b);
		
		System.out.println("Customer Id is :-"+c.getCId());
		System.out.println("Customer Name is :-"+c.getCName());
		System.out.println("Customer bank balance is :-"+c.getCbal());
		System.out.println(c.getBb());

		

	}

}
