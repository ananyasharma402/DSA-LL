package Hashing;
import java.util.*;

public class Countfreq {
    public static void main(String[] args) {

        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Print frequency
        for (char ch : map.keySet()) {

            System.out.println(ch + " = " + map.get(ch));
        }
    }
}


