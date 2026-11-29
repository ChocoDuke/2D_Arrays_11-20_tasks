import java.util.Scanner;
public class Task16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[6];
        int passedCount = 0;
        System.out.println("Введите 6 оценок(от 0 до 100):");
        for (int i = 0; i < scores.length; i++) {
            scores[i] = scanner.nextInt();
            if (scores[i] >= 60) {
                passedCount++;
            }
        }
        System.out.println("Passed: " + passedCount);
        scanner.close();
    }
}