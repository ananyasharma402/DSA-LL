package Hashing;
    import java.util.*;

public class Firstnonrepeating {
    public static void main(String[] args) {

        String s = "aabbcde";

        HashMap<Character, Integer> map = new HashMap<>();

        //  Count frequency
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // first no
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (map.get(ch) == 1) {
                System.out.println(ch);
                return;
            }
        }

        System.out.println("No non-repeating character");
    }
}


