public class Task20 {
    public static void main(String[] args) {
        int[][] matrix = {
                {2, 8, 3, 1},
                {9, 4, 6, 5},
                {7, 0, 11, 2}
        };
        for (int row = 0; row < matrix.length; row++) {
            int max = matrix[row][0];
            for (int col = 1; col < matrix[row].length; col++) {
                if (matrix[row][col] > max) {
                    max = matrix[row][col];
                }
            }
            System.out.println("Row " + row + " max: " + max);
        }
    }
}