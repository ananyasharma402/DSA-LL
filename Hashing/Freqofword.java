package Hashing;

import java.util.*;

public class Freqofword{
    public static void main(String[] args) {

        String str = "java is easy and java is powerful";

        String[] words = str.split(" ");

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println(map);
    }
}
