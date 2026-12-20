public class Replacestr {

    public static int characterReplacement(String s, int k) {

        int[] freq = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Increase frequency
            freq[ch - 'A']++;

            // Maximum frequency of a character
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // Characters that need replacement
            int windowSize = right - left + 1;

            int replacements = windowSize - maxFreq;

            // Shrink window if replacements exceed k
            if (replacements > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            // Update maximum length
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {

        String s = "AABABBA";
        int k = 1;

        System.out.println(characterReplacement(s, k));
    }
}
 

