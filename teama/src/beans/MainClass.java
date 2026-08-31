package beans;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
     PersonBeans p =new PersonBeans();
    System.out.println("Enter person Id");
    p.setPid(sc.nextInt());
    
    System.out.println("Enter Person Name");
    p.setPname(sc.nextLine());
     
     System.out.println("Person Id :-"+p.getPid());
     System.out.println("Person Name :-"+p.getPname());
     
     ProfBean pr= new ProfBean();
     System.out.println("Enetr prof Id");
     pr.setProfid(sc.nextInt());
     System.out.println("Enter Prof name");
     pr.setProfname(sc.nextLine());
     pr.setPb(p);
     // p is object of PersonBean
     
     System.out.println("Prof Id :-"+pr.getProfid());
     System.out.println("Prof Name :-"+pr.getProfname());
     System.out.println(pr.getPb());
	}
}
