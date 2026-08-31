package device;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc= new Scanner(System.in);
    DeviceBean d = new DeviceBean();
    System.out.println("Enetr Device Id");
    d.setDeviceId(sc.nextInt());
    
    System.out.println("Enetr Device Name");
    d.setDeviceName(sc.next());
    
    System.out.println("Enetr Device OS");
    d.setDeviceOS(sc.nextLine());
    sc.nextLine();
    		
    System.out.println("Enter KernalVersion");
    d.setKernalVersion(sc.nextLine());
    
    System.out.println("Enter Manf Date");
    d.setManf_Date(sc.nextLine());
    
    System.out.println("Enter IMEI CODE");
    d.setIMEI_Code(sc.nextLine());
    
    System.out.println("Enter Ram Details");
    d.setRAM_Details(sc.nextLine());
    
    System.out.println("DeviceType");
    d.setDeviceType(sc.nextLine());
    
    System.out.println("Set Password");                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   
    d.setPassword(sc.nextLine());
    
    System.out.println("Confirm Password");
    d.setConfirm_Password(sc.nextLine());
    
    
    if(d.getPassword().equals(d.getConfirmPassword()))
    {
    	System.out.println("Device Id :- " +d.getDeviceId());
    	System.out.println("Device Name :- " +d.getDeviceName());
    	System.out.println("Device OS :-" +d.getDeviceOS());
    	System.out.println("kernalVersion :-" +d.getKernalVersion());
    	System.out.println("Manf Date :-" +d.getManf_Date());
    	System.out.println("IMEI Code :-" +d.getIMEI_Code());
    	System.out.println("RAM Details :- "+d.getRAM_Details());
    	System.out.println("Device Type:-"+d.getDeviceType());
    			
    }
    else
    {
    	System.out.println("Password and Confirm Password do not match");
    	System.out.println("Device Information can not displayed");
    }
	}

}
