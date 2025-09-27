package LogicalPrograms.Arrays;

import java.util.HashMap;

public class sumOfPairs {
    public static void main(String[] args) {
        int [] ar = {1,2,15,19,8,5,10,10};

        for(int i = 0; i < ar.length; i++){
            for(int j = i + 1; j < ar.length; j++){
                if (ar[i] + ar[j] == 20){
                    System.out.println(ar[i] + " , "+ ar[j]);
                }
            }
        }
    }
}
