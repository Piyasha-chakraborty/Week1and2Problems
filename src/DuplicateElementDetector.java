import java.util.*;

public class DuplicateElementDetector {

    public static void main(String[] args) {

        int[] numbers = {4, 7, 2, 9, 4, 7, 10, 3, 2};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : numbers) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        System.out.println("Duplicate Elements:");

        for (int dup : duplicates) {
            System.out.println(dup);
        }
    }
}