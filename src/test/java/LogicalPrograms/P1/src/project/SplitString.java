package project;

public class SplitString {

	public static void main(String[] args)
	{
		String str1 = "AP;TG;TN;KA;DEL";
		String []arrstr = str1.split(";");
		for(int i=0;i<arrstr.length;i++)
		{
		System.out.println(arrstr[i]);
		}
		
		System.out.println("-------------------");
		String a="Hello Java welcome";
		String[] b = a.split(" ");
		for(String s1:b)
		{
			System.out.println(s1);
		}
		
		String s="The Page no (420 page)";
		String[] p=s.split("no");
		System.out.println(p[0].trim());
		
		String r="Showing 1 to 10 of (420 Pages)";
		int l = r.indexOf("(");
		int k = r.indexOf("Pages");
		System.out.println(r.substring(l+1, k-1));
		

}}

	
	