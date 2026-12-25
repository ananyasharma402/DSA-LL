
import java.util.*;

public class Countanagrams {

    public static int countAnagrams(String txt, String pat) {

        int n = txt.length();
        int k = pat.length();

        if (k > n) return 0;

        int[] freq = new int[26];

        // Store frequency of pattern characters
        for (int i = 0; i < k; i++) {
            freq[pat.charAt(i) - 'a']++;
        }

        int count = 0;
        int i = 0;

        for (int j = 0; j < n; j++) {

            // Include current character
            freq[txt.charAt(j) - 'a']--;

            // Window size becomes k
            if (j - i + 1 == k) {

                boolean isAnagram = true;

                for (int x = 0; x < 26; x++) {
                    if (freq[x] != 0) {
                        isAnagram = false;
                        break;
                    }
                }

                if (isAnagram) {
                    count++;
                }

                // Remove outgoing character
                freq[txt.charAt(i) - 'a']++;
                i++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        String txt = "forxxorfxdofr";
        String pat = "for";

        System.out.println(countAnagrams(txt, pat));
    }
}
