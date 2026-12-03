public class Task3 {
    public static void main(String[] args) {
        int[][] matrix = {
            {4, 7, 1},
            {9, 3, 6},
            {2, 8, 5}
        };
        int sum = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
        }

        System.out.println("Sum of all elements: " + sum);
    }
}
