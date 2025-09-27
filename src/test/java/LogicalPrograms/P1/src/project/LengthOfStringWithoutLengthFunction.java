package project;

public class LengthOfStringWithoutLengthFunction
{
	public static void main(String[] args)
	{
		String str="Hello Java";
		
		System.out.println(str.length());
		
		System.out.println(str.lastIndexOf(""));    //1st approach
		
		int count=0;                                //2nd approach
		for(char s1:str.toCharArray())
		{
			count++;
		}
		System.out.println(count);
	}
}
