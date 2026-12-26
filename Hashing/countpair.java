package Hashing;
import java.util.*;

class Solution {
    public int countPairs(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int num : nums) {

            int complement = k - num;

            if (map.containsKey(complement)) {
                count += map.get(complement);
            }

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        return count;
    }
}
