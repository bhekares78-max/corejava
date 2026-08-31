package teama;

import java.util.Scanner;
import java.util.Scanner;
public class Prime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		boolean flag = false;
		for(int i=2;i<n;i++)
{
	if(n%i==0)
	{
		flag = true;
		
		
	}
	if(flag==false)
	{
		System.out.println(n+" is prime number");
	}
	else
	{
		System.out.println(n+" is not prime number");

	}
}

	}

}
