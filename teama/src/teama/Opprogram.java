package teama;
import java.util.Scanner;
public class Opprogram {

	static Scanner sc=new Scanner(System.in);
	static double Bal=0.0;
	public static void Deposite()
	{
		System.out.println("Enetr the amount to deposit");
		double dep=sc.nextDouble(); //500
		if(dep>=100) //500>=100
		{
			System.out.println(dep+" amount has been deposited successfully");
			Bal=Bal+dep;
		}
		else
		{
			System.err.println("please enter the amunt greater than RS.100");
			Deposite();
		}
	}
	
	public static void Withdraw()
	{
		System.out.println("Enetr the amount to withdraw");
		double wit=sc.nextDouble(); //500
		if(Bal<=100)
		{
			System.out.println("insufficient balance. please deposit money");
			choice();
		}
		else
		{
			
		
		if(wit>=100) //500>=100
		{
			System.out.println(wit+" amount has been withdraw successfully");
			Bal=Bal-wit;
		}
		else
		{
			System.err.println("please enter the amunt greater than RS.100");
			Withdraw();
		}
		}
	}
	
	public static void choice()
	
		{
			System.out.println("Enter your choice..\n1.DEPOSITE \n2.WITHDRAW \n3.CHECK BALANCE");
			int a=sc.nextInt();
			
			switch(a)
			{
			case 1:
		Deposite();
				break;
				
			case 2:
				Withdraw();
				break;
				
			case 3:
				System.out.println("Your current Balance is" +Bal);
				break;
				
				default :
					System.out.println("Invalid choice..");
			}
		}
public static void Transaction()
{
	choice();
	System.out.println(" do you want to continue... yes/no");
	String option=sc.next();
	if(option.equalsIgnoreCase("yes"))
	{
		Transaction();
	}
	else if(option.equalsIgnoreCase("No"))
	{
		System.out.println("Thank you for using our service");
	}
}
public static void pinverify()	
{
	String CP= "1234";
    String pin;
    
    for(int i=1;i<=3;i++)
    {
    	System.out.println("Enetr your pin number");
    	pin=sc.next();
        
    	if(pin.equals(CP))
    	{
    		System.out.println("pin is valid");
    		Transaction();
    		break;
    	}
    	else
    	{
    		if(i < 3)
    		{
    			System.out.println("pin is invalid");
    			Transaction();
    		}
    		else {
    			System.out.println("your acc is blocked");
    		}
    	}
    }
    
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pinverify();

	}
}
