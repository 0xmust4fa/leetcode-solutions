import java.util.Scanner;
 
public class Beautiful_Matrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] matrix = new int[5][5];
        int move = 0;
 
        // input of array
        for (int i=0; i < matrix.length; i++){
            for (int j=0; j < matrix.length; j++){
                matrix[i][j] = input.nextInt();
                if (matrix[i][j] == 1) {
                    move = Math.abs(i - 2) + Math.abs(j - 2);
                }
            }
        }
        System.out.println(move);
        input.close();
    }
}