package Hashing;
    import java.util.*;

public class Uniqueset {
    public static void main(String[] args) {

        String s1 = "aabbc";
        String s2 = "cbaba";

        HashSet<Character> set1 = new HashSet<>();
        HashSet<Character> set2 = new HashSet<>();

        for (char ch : s1.toCharArray()) {
            set1.add(ch);
        }

        for (char ch : s2.toCharArray()) {
            set2.add(ch);
        }

        if (set1.equals(set2)) {
            System.out.println("Same unique characters");
        } else {
            System.out.println("Different characters");
        }
    }
}

