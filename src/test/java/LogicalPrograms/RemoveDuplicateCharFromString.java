package LogicalPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateCharFromString {
    public static void main(String[] args) {
        String str = "aabbbcccc";

        Set<Character> charSet = new LinkedHashSet<>();

       char [] ch = str.toCharArray();

       for(char c :ch){
           charSet.add(c);
       }

       StringBuilder sb = new StringBuilder();
       for(Character character:charSet){
           sb.append(character);
       }

        System.out.println(sb);
    }
}
