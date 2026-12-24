import java.util.*;
public class Uniquesubstring {
    

    public static void main(String[] args) {

        String s = "aabacbebebe";
        int k = 3;

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLen = -1;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Add character to map
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // Shrink window if distinct characters > k
            while (map.size() > k) {

                char leftChar = s.charAt(left);

                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                left++;
            }

            // Update answer only when exactly k unique characters
            if (map.size() == k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }

        System.out.println("Maximum length: " + maxLen);
    }
}

