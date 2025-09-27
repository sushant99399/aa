package project;

public class Constructors 
{

		int StuId; String StuName;
		Constructors()
		{
			StuId=10; StuName="Ram";
		}
	
		Constructors(int a,String b)
		{
			StuId=a;StuName=b;
		}
	public static void main(String[] args) 
	{
		
		Constructors t1=new Constructors();
		System.out.println("Student name is : "+t1.StuName);
		System.out.println("Student Id is : "+t1.StuId);
	    
		Constructors t2=new Constructors(20,"laxman");
		System.out.println("Student name is : "+t2.StuName);
		System.out.println("Student Id is : "+t2.StuId);
		Constructors t3=new Constructors(15,"Bharat");
		System.out.println("Student name is : "+t3.StuName);
		System.out.println("Student Id is : "+t3.StuId);
	}
	

}


