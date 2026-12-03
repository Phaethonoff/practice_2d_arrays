public class Task4 {
    public static void main(String[] args) {
        int[][] matrix = {
            {3, 8, 5},
            {12, 7, 4},
            {9, 6, 11}
        };
        int even = 0;
        int odd = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }
        }

        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
    }
}
