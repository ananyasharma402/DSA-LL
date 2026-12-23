import java.util.*;
public class Chocodistribution {
    public static void main(String[] args) {

        int[] arr = {7, 3, 2, 4, 9, 12, 56};
        int m = 3;

        // Step 1: Sort the array
        Arrays.sort(arr);

        // Step 2: Initialize minimum difference
        int minDiff = Integer.MAX_VALUE;

        // Step 3: Sliding window
        for (int i = 0; i <= arr.length - m; i++) {

            int diff = arr[i + m - 1] - arr[i];

            minDiff = Math.min(minDiff, diff);
        }

        System.out.println("Minimum Difference = " + minDiff);
    }
}


