package project;

public class Prime_Number 
{
	public static void main(String[] args) 
	{
		int num=3;
		int count=0;
		if(num>1) 
		{
			for(int i=1;i<=num;i++)
			{
				if(num%i==0)
					System.out.println(num%i);
					count++;
			}
			if(count==2)
			{
				System.out.println("Prime number");
			}
			else
			{
				System.out.println("Not prime number");
			}
		}
		else
		{
			System.out.println("Not prime number");
		}
	}
}
