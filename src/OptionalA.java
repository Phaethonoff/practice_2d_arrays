public class OptionalA {
    public static void main(String[] args) {
        int[][] matrix = {
            {4, 9, 2, 7},
            {8, 1, 6, 3},
            {5, 12, 0, 6}
        };
        int bestRow = 0;
        int bestSum = 0;

        for (int i = 0; i < matrix.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                rowSum += matrix[i][j];
            }
            System.out.println("Row " + i + " sum: " + rowSum);
            if (i == 0 || rowSum > bestSum) {
                bestSum = rowSum;
                bestRow = i;
            }
        }

        System.out.println("Largest sum is in row " + bestRow + ": " + bestSum);
    }
}
