import java.util.Arrays;
public class Task17 {
    public static void main(String[] args) {
        int[] original = {1, 3, 5, 2, 4, 6};
        int[] doubled = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            doubled[i] = original[i] * 2;
        }
        System.out.println("riginal: " + Arrays.toString(original));
        System.out.println(" Doubled:  " + Arrays.toString(doubled));
    }
}