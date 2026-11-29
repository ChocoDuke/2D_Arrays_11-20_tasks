public class Task18 {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4, 5, 6};
        int[] second = {1, 8, 3, 9, 5, 0};
        int matches = 0;
        for (int i = 0; i < first.length; i++) {
            if (first[i] == second[i]) {
                matches++;
            }
        }
        System.out.println("Matches:" + matches);
    }
}