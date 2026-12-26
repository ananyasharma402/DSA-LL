package Hashing;
import java.util.*;
public class removeduplicates {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 5, 1, 6, 3};

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {

            if (set.contains(num)) {
                duplicates.add(num);
            } else {
                set.add(num);
            }
        }

        System.out.println(duplicates);
    }
}

