package Hashing;

import java.util.*;

public class Subarray01 {
    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 1, 1, 0, 0};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        // Prefix sum 0 occurs before the array starts
        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            // Replace 0 with -1
            if (arr[i] == 0) {
                sum += -1;
            } else {
                sum += 1;
            }

            // If sum already exists
            if (map.containsKey(sum)) {

                int len = i - map.get(sum);
                maxLen = Math.max(maxLen, len);

            } else {
                // Store only first occurrence
                map.put(sum, i);
            }
        }

        System.out.println("Maximum Length: " + maxLen);
    }
}
