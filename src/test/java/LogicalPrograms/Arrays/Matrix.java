package LogicalPrograms.Arrays;

public class Matrix {

    public static void main(String[] args) {
        int [][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int miniDiagonalSum = 0;
        int secondaryDiagonalSum = 0;

        for (int i = 0; i < 3; i++){
            miniDiagonalSum = miniDiagonalSum + matrix[i][i];  // (0,0), (1,1), (2,2)
            secondaryDiagonalSum = secondaryDiagonalSum + matrix[i][2 - i];
        }
        System.out.println(miniDiagonalSum);
        System.out.println(secondaryDiagonalSum);
    }
}
