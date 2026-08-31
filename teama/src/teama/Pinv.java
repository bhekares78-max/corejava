package teama;
import java.util.Scanner;

public class Pinv {
	 public static void pinverify()
	 {
		 Scanner sc = new Scanner(System.in);
		 String pin = "4567";
		 System.out.println("Enetr a pin number");
		 String p= sc.next();
		 
		 if(pin.equals(p))
		 {
			 System.out.println(("Pin is valid"));
		 }
		 else {
			 {
				 System.err.println("Pin is invalid");
				 pinverify();
			 }
		}
	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		pinverify();

	}

}
