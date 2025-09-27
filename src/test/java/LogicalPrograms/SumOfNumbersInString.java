package LogicalPrograms;

public class SumOfNumbersInString {

    public static void main(String[] args) {
        String str = "nsdg5g2&1lo";

        int sum = 0;

        for (char ch :str.toCharArray()){
            if (Character.isDigit(ch)){
                sum = sum + Character.getNumericValue(ch);
            }
        }
        System.out.println(sum);
    }
}
