package project;

public class Convert_StringTo_Integer 
{
	public static void main(String[] args) 
	{
		//first way 
		String str="500";
		int i=Integer.parseInt(str);
		System.out.println(i);
		
		//second way
		String s="700";
		int j=Integer.valueOf(s);
		System.out.println(j);
		
		int a=12;
		String b=Integer.toString(a);  //int to String
		System.out.println(b);
	}
}
