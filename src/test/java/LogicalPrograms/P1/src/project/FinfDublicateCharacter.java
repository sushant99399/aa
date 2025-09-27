package project;

import java.util.HashMap;
import java.util.Set;

public class FinfDublicateCharacter
{
	public static void main(String[] args) 
	{
		String str="Great Responsability";
		
		HashMap<Character,Integer> mp=new HashMap<Character,Integer>();
		
		for(int i=0;i<str.length();i++)
		{
			char s1=str.charAt(i);
			
			if(mp.containsKey(s1))
			{
				mp.put(s1, mp.get(s1)+1);
			}
			else 
			{
				mp.put(s1, 1);
			}
		}
		
		Set<Character> keys = mp.keySet();
		for(Character key:keys)
		{
			if(mp.get(key)>1)
			{
				System.out.println(key+" "+mp.get(key));
			}
		}
	}
}
