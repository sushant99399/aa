package LogicalPrograms;

import java.util.HashMap;

public class RomanToIntegerSum {
    public static void main(String[] args) {
        String str = "IV";

        int sum = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);

        for (char ch :str.toCharArray()){
            if (map.containsKey(ch)){
                sum = sum + map.get(ch);
            }
        }
        System.out.println(sum);
    }
}
