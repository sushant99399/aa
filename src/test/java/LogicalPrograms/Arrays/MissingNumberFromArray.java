package LogicalPrograms.Arrays;

import java.util.HashSet;

public class MissingNumberFromArray {
    public static void main(String[] args) {
        int [] ar ={1,2,4,5};
        int n = ar.length +1;
        int totalSum = n*(n + 1) / 2;
        int arraySum = 0;

        for(int a : ar){
            arraySum = arraySum + a;
        }

        int missing = totalSum - arraySum;
        System.out.println(missing);

        System.out.println("-------------------------------");

        // If multiple missing numbers

        int [] array = {1,2,4,6,8};

        int totalNumbers = 8;

        HashSet<Integer> set = new HashSet<>();
        for (int arr : array){
           set.add(arr);
        }

        for (int i = 1; i<= totalNumbers; i++){
            if(!set.contains(i)){
                System.out.println("missing numbers are : "+ i);
            }
        }
    }
}
