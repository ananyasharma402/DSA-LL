package Hashing;
/* import java.util.*;
public class Longestarraysum {
   int Longestsubarray(int nums[],int n ,int k) {
    HashMap<Integer, Integer> remMap = new Hashmap<>();
     remMap.put(0,-1);//putting 0 at idx -1
     int sum = 0, maxLen=0;
     for(int i=0; i<n ;i++){
        sum+=nums[i];//x
         int rem = sum%k;
         if (remMap.containsKey(rem)){
            int len = i-remMap.get(rem);
            maxLen = Math.max(maxLen,len);
         }else{
            remMap.put(rem,i);
         }
     }
     return maxLen;
     
   }
} */


import java.util.*;

class Longestarraysum {
    public int longestSubarray(int[] arr, int k) {
        HashMap<Long, Integer> map = new HashMap<>();

        long sum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            // Case 1: Subarray starts from index 0
            if (sum == k) {
                maxLen = i + 1;
            }

            // Case 2: Check if previous prefix sum exists
            long rem = sum - k;

            if (map.containsKey(rem)) {
                int len = i - map.get(rem);
                maxLen = Math.max(maxLen, len);
            }

            // Store first occurrence only
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        return maxLen;
    }
}

