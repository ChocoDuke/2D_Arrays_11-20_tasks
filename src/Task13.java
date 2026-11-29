import java.util.Scanner;
public class Task13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {5, 2, 8, 2, 7, 1, 9, 4};
        System.out.print(" Ведите число для поиска: ");
        int target = scanner.nextInt();
        int foundIndex = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                foundIndex = i;
                break;
            }
        }
        if (foundIndex != -1) {
            System.out.println(" Index: " + foundIndex);
        } else {
            System.out.println("Not found");
        }
        scanner.close();
    }
}