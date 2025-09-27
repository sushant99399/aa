package project;

public class Pr1 
{
	static int a;
	static char b;
	Pr1()
	{
		a=10;
		b='c';
	}
	Pr1(int s, int r)
	{
		a=20;
		b='d';
	}
	Pr1(int g,int m, int w)
	{
		a=30;
		b='e';
	}
	public static void main(String[] args) 
	{
		new Pr1(10,10);
		System.out.println(a);
		System.out.println(b);
//    
			
		
	}

}
