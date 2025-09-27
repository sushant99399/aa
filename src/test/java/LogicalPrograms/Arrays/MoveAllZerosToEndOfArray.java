package LogicalPrograms.Arrays;

public class MoveAllZerosToEndOfArray {
    public static void main(String[] args) {
        int []arr = {0,1,0,2,3};
        int index = 0;
        for(int num : arr){
            if(num != 0){
                arr[index++] = num;
            }
        }
        while (index<arr.length){
            arr[index++] = 0;
        }

        for (int a : arr){
            System.out.println(a);
        }
    }
}
