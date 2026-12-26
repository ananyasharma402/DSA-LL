package Hashing;
import java.util.*;

public class Union{
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 3, 5, 6};

        HashSet<Integer> set = new HashSet<>();

        // Insert elements of first array
        for (int num : arr1) {
            set.add(num);
        }

        // Insert elements of second array
        for (int num : arr2) {
            set.add(num);
        }

        System.out.println(set);
    }
}

