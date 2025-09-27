package LogicalPrograms;

import com.microsoft.schemas.office.visio.x2012.main.SectionType;

import java.util.Set;

public class CountVowelsAndConsonantsInString {

	public static void main(String[] args)
	{
		String str = "Hello World";
		str = str.toLowerCase();  // convert to lowercase for simplicity

		int vowels = 0, consonants = 0;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ch >= 'a' && ch <= 'z') { // only consider alphabets
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					vowels++;
				} else {
					consonants++;
				}
			}
		}

		System.out.println("Vowels: " + vowels);
		System.out.println("Consonants: " + consonants);

		System.out.println("---------------------------------------------");

		//   Should use this approach

		int v = 0; int c = 0;
		Set<Character> vowelSet = Set.of('a','e','i','o','u');
		for (char ch :str.toCharArray()){
			if (Character.isLetter(ch)){
				if (vowelSet.contains(ch))
					v++;
				else c++;
			}
		}
		System.out.println("Vowels - "+v);
		System.out.println("Consonants - "+c);

}}

	
	