package teama;

public class Primenumber {

	public static void main(String[] args) {
		for (int n=2; n<100;n++)
		{
			boolean flag = false;
			for (int i=2; i<n;i++)
			{
				if(n%i==0)
				{
					flag = true;
				}
				
			}
			if(flag == false)
			{
				System.out.println(n);
			}
		}

	}

}
