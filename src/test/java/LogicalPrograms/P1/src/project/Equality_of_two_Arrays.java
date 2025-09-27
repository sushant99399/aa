package project;

import java.util.Arrays;

public class Equality_of_two_Arrays 
{
	public static void main(String[] args) 
	{
		int a1[]= {1,2,3,4};
		int a2[]= {1,2,3,4};
		
		boolean status=true;
		if(a1.length==a2.length)
		{
			for(int i=0;i<a1.length;i++)
			{
				if(a1[i] != a2[i])
				{
					status=false;
				}
			}
		}
		else
		{
			status=false;
		}
		if (status==true)
		{
			System.out.println("Arrays are equal");
		}
		else
		{
			System.out.println("Arrays are not equal");
		}
	
	           //OR//
//		int a[]= {10,20,30};
//		int b[]= {50,60,70};
//		int c[]= {50,60,60};
//		
//		System.out.println(Arrays.equals(a, b));
//		System.out.println(Arrays.equals(a, c));
//		System.out.println(Arrays.equals(b, c));
//	
	
	
	
	
	
	}
}
