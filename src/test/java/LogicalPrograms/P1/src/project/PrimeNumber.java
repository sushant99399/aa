package project;

public class PrimeNumber 
{
	 public static void main(String[] args)
	   {

	int num=3,temp=0;
	 for(int i=2;i<num;i++)   //if i take 1 or 2 for loop condition will false as 1<1 2<2 
	 {                        
	    if(num%i==0)
		{
		temp=temp+1;
		}
	  }
		if(temp==0)
		{
		System.out.println("Prime number");
		}
		else
		{
		System.out.println("not prime");
		}
	}	
}
