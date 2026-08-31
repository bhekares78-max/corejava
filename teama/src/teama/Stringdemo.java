package teama;

import java.util.Scanner;

public class Stringdemo {

	public static void main(String[] args) {
		// String is non prmitive datatype
		Scanner sc=new Scanner(System.in);
		String a= " Have a Bad day";
		String b= "have a bad day";
		//  i=1  i<25
		for(int i=0; i<a.length(); i++)
		{
			System.out.println("position "+i+" value "+a.charAt(i));
		}
		//charAt() is predefinded method of string
		// it is used to print string value position wise
		
		if(a.equals(b))
		{
			System.out.println("match found");
		}
		else
		{
			System.out.println("match not found");
		
	}
	if(a.equalsIgnoreCase(b))
	{
		System.out.println("match found");
	}
	else
	{
		System.out.println("match not found");
	}
	System.out.println("Enter your name:-");
	String n=sc.nextLine();
	// next is predefined method of scanner class
	// it is used to store only first single word inside the variable
	
	// next line() is predefined method of scanner class
	// it is used to store multiple words and paragraph inside the variable
	
	System.out.println("Welcome "+n);
	
	System.out.println("Upper case values:- "+n.toUpperCase());
	System.out.println("Lower case values:-"+n.toLowerCase());
	
	String str=" job placement at mumbai";
	System.out.println(str.replace("Mumbai", "Pune"));
	String str1="          core java with automation";
	
	// replace() is predefineded  method of string
	// it is used to replace old data with the new data
	
	// trim is predefinded method of string
	// it is used to remove extra space given at the start of string
	
	System.out.println(str1);
	System.out.println(str.trim());
	}	
	
	
	}
	






   
