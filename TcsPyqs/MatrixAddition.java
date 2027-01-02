import java.util.Arrays;
import java.util.Scanner;

public class MatrixAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array:");
        int r = sc.nextInt(), c = sc.nextInt();

        int[][] matrix1 = new int[r][c];
        int[][] matrix2 = new int[r][c];

        int[][] sum = new int[r][c];

        for (int row = 0; row < matrix1.length; row++) {
            for (int col = 0; col < sum.length; col++) {
                System.out.print("Enter the value in matrix one:");
                matrix1[row][col] = sc.nextInt();
            }
        }

        for (int row = 0; row < matrix1.length; row++) {
            for (int col = 0; col < sum.length; col++) {
                System.out.print("Enter the value in matrix two:");
                matrix2[row][col] = sc.nextInt();
            }
        }

        for (int row = 0; row < matrix1.length; row++) {
            for (int col = 0; col < sum.length; col++) {
                sum[row][col] = matrix1[row][col] + matrix2[row][col];
            }
        }

        for (int row = 0; row < matrix1.length; row++) {
            for (int col = 0; col < sum.length; col++) {
                System.out.println(sum[row][col]);
            }
        }

        System.out.println(Arrays.deepToString(sum));
    }
}
