package teama;

import java.util.Scanner;

public class Pinverify {

	public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    String CP= "1234";
    String pin;
    
    for(int i=1;i<=3;i++)
    {
    	System.out.println("Enetr your pin number");
    	pin=sc.next();
        
    	if(pin.equals(CP))
    	{
    		System.out.println("pin is valid");
    		break;
    	}
    	else
    	{
    		if(i < 3)
    		{
    			System.out.println("pin is invalid");
    		}
    		else {
    			System.out.println("your acc is blocked");
    		}
    	}
    }
    
    sc.close();
	}

}
