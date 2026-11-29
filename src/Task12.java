import java.util.Scanner;
    public class Task12 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int[] numbers = new int[10];
            int count = 0;
            System.out.println(" Введите 10 целыхчисел: ");
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = scanner.nextInt();
                if (numbers[i] % 3 == 0) {
                    count++;
                }
            }
            System.out.println(" Count: " + count);
            scanner.close();
        }
    }