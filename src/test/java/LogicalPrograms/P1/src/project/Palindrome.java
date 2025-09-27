package project;

import java.util.Scanner;

public class Palindrome 
{
    public static void main (String[] args) 
    {

//    	String str="mom";
//    	String rev="";
//    	
//    	for(int i=str.length()-1;i>=0;i--)
//    	{
//    		rev=rev+str.charAt(i);
//    	}
//    	
//    	System.out.println(rev);
//         
//    	if(str.equals(rev))
//    	{
//    		System.out.println("It is Palindrome");
//    	}
//    	else
//    	{
//    		System.out.println("Not Palindrome");
//    	}
    	Scanner sc =new Scanner(System.in);
    			System.out.println("Enter number ");
    			String num=sc.next();
    			String rev="";
    			for(int i=num.length()-1;i>=0;i--)
    			  {
    			    rev=rev+num.charAt(i);
    			  }
    			 System.out.println(rev);
    			 
    			 if(num.equals(rev))
    			 {
    				 System.out.println("Its Palindrome number");
    			 }
    			 else
    			 {
    				 System.out.println("Not palindrome number");
    			 }
    }
}

