package project;

public class Palindrome_while 
{
	public static void main(String[] args) 
	{
		int num=121;int temp=num;
		int rev=0;int rem;
		
		while(temp!=0)
		{
			rem=temp%10;      //1  2   1 
			rev=rev*10+rem;   //1  12  121
			temp=temp/10;     //12 1   0
		}
		
		if(num==rev)
		{
			System.out.println("It is Palindrome number");
		}
		else
		{
			System.out.println("not Palindrome number");
		}
	}
	
}


       