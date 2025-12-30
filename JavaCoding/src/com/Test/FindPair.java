package com.Test;
import java.util.HashSet;

public class FindPair {
    public static void findPairs(int[] arr, int target) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;
            if (set.contains(complement)) {
                System.out.println("Pair is in: (" + num + ", " + complement + ")");
            }
            set.add(num);
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 4, 2, 3, 5, 7, 8, 6};
        int target = 9;
        findPairs(arr, target);
    }
}
