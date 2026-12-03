public class Task12 {
    public static void main(String[] args) {
        int[][] scores = {
            {85, 90, 78, 92},
            {70, 65, 88, 73},
            {95, 82, 91, 87}
        };
        int max = scores[0][0];
        int total = 0;

        for (int i = 0; i < scores.length; i++) {
            int sum = 0;
            for (int j = 0; j < scores[i].length; j++) {
                sum += scores[i][j];
                total += scores[i][j];
                if (scores[i][j] > max) {
                    max = scores[i][j];
                }
            }
            double average = (double) sum / scores[i].length;
            System.out.println("Student " + (i + 1) + " average: " + average);
        }

        double overall = (double) total / (scores.length * scores[0].length);
        System.out.println("Class maximum: " + max);
        System.out.println("Overall average: " + overall);
    }
}
