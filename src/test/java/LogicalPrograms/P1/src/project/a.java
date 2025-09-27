package project;

public class a 
{
	public static void main(String[] args) 
	{
		
	
	int arr[]={6,2,7,1,10};
	int b=arr[0];  //6

	for(int i=1;i<arr.length;i++)
	{
	  if (arr[i]<b)  //7 //1
	   {
	    b=arr[i]; //2  //1
	   }
	}
	System.out.println(b);
}
}