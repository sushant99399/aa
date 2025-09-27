package ClassWork.Exceotionn_Handling;

public class f 
{

	public static void main(String[] args)
	{
		System.out.println("start");
		
		
		try 
		{
			int c=10/0;
			System.out.println("result is "+ c);
		} 
		catch (ArithmeticException e) 
		{
			System.out.println("something went wrong please check the exception"+e.getMessage());
			System.out.println("seeems you have entered zero please provide value>0");
		}
		System.out.println("end");
		
		
		
		
	}
	
}
