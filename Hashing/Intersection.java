package Hashing;
   import java.util.*;
    public class Intersection {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 4, 5};

        HashSet<Integer> set = new HashSet<>();

        // Store first array in HashSet
        for (int num : arr1) {
            set.add(num);
        }

        // Find common elements
        for (int num : arr2) {
            if (set.contains(num)) {
                System.out.println(num);
                set.remove(num);
            }
        }
    }
} 

