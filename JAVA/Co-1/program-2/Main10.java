import java.util.Scanner;

public class Main10 {
    public static void main(String[] args) {
        int[][] matrix1 = new int[2][3];
        int[][] matrix2 = new int[2][3];
	int[][] sum = new int[2][3];

        Scanner scanner = new Scanner(System.in); 

        System.out.println("Enter 6 elements of matrix 1:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Matrix 1 elements are:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }

       
        System.out.println("Enter 6 elements of matrix 2:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                matrix2[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Matrix 2 elements are:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix2[i][j] + " ");
            }
            System.out.println();
        }
	System.out.println("Sum of Matrix elements are:");
	for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
		sum[i][j] = matrix1[i][j] + matrix2[i][j];
		System.out.print(sum[i][j] + " ");
    }
System.out.println();
}
}
}