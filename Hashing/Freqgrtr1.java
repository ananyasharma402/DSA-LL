package Hashing;
import java.util.*;

public class Freqgrtr1{
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 5, 1, 3, 6};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency 
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        //  elements more than once
        for (int num : map.keySet()) {
            if (map.get(num) > 1) {
                System.out.println(num);
            }
        }
    }
}

