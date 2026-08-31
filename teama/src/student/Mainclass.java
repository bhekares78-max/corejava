package student;

import java.util.Scanner;

public class Mainclass {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
   StudBean s= new StudBean();
   System.out.println("Enter Student Roll No:-");
   s.setStudrollno(sc.nextInt());
   System.out.println("Enter Student name:-");
   s.setStudname(sc.next());
   System.out.println("Enter Student Fess:-");
   s.setStudfees(sc.nextDouble());
   
   System.out.println("Student Rollno :-" +s.getStudrollno());
   System.out.println("Student Name:-" +s.getStudname());
   System.out.println("Student Fess :-" +s.getStudfees());
	}

}
