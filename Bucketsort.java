import java.util.*;

public class Bucketsort {
    public static void main(String[] args) {

        double[] arr = {0.42, 0.32, 0.23, 0.52,
                        0.25, 0.47, 0.51};

        int n = arr.length;

        // Step 1: Create buckets
        ArrayList<Double>[] buckets = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            buckets[i] = new ArrayList<>();
        }

        // Step 2: Distribute elements
        for (double num : arr) {

            int index = (int)(num * n);

            buckets[index].add(num);
        }

        // Step 3: Sort individual buckets
        for (int i = 0; i < n; i++) {
            Collections.sort(buckets[i]);
        }

        // Step 4: Combine buckets
        int index = 0;

        for (int i = 0; i < n; i++) {
            for (double num : buckets[i]) {
                arr[index++] = num;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}


