package project;

public class ReverseString_using_While 
{
	public static void main(String[] args) 
	{
		String str="Hello java"; String rev="";
		int a=str.length()-1;
		while(a>=0)
		{
		   rev=rev+str.charAt(a);
		   a--;
		}
		System.out.println(rev);
	}
	
}
