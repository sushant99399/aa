package project;

public class Swaping_Numbers 
{

	public static void main(String[] args) 
	{
		int a=10; int b=20;
//		logic 1
		int t=a;
		a=b;
		b=t;
		System.out.println("After Swaping values are "+ a +" "+ b );
		
//		logic 2
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After Swaping values are "+ a +" "+ b );
		
//		logic 3
		a=a*b;
		b=a/b;
		a=a/b;
		System.out.println("After Swaping values are "+ a +" "+ b );
		
		
//		logic 4
		b=a-b+(a=b);
		System.out.println("After Swaping values are "+ a +" "+ b );

	}

}
