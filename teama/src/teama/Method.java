package teama;

public class Method {

	
	// Basic method
	public void add()
	{
		// body of method 
		int a=5, b=10;
		System.out.println("Addition "+(a=b));
	}
	public void sub()
	{
		int c=4, d=5;
		System.out.println("sub "+(c-d));
		
	}
	
	// Method With Parameters
	public void sub(int e, int f, int g)
	{
		System.out.println((e-f-g));
	}
	
	// method without void 
	public int div()
	{
	
		return 10/2;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Method m = new Method();
      
      m.add();
      m.sub();
      m.sub(20,5,5);
      System.out.println("Div is :- "+m.div());
	}

}
