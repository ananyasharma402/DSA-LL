package Hashing;
import java.util.*;
public class Duplicatehash {

    public static void main(String[] args) {

        int[] arr = {4, 2, 4, 1, 2, 5, 1, 6};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println(set);
    }
}

