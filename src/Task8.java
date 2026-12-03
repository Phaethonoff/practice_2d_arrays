import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrix = {
            {4, 15, 7},
            {22, 9, 13},
            {1, 18, 10}
        };

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int count = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] > number) {
                    count++;
                }
            }
        }

        System.out.println("Values greater than " + number + ": " + count);
    }
}
