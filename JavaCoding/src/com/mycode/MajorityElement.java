package com.mycode;

import java.util.HashMap;

public class MajorityElement {
    public static int max(int[] arr) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        int maxCount = 0;  // To track the highest frequency
        int maxElement = -1;  // To track the element with the highest frequency

        for (int i : arr) {
            h1.put(i, h1.getOrDefault(i, 0) + 1); // Increment count for the element
            if (h1.get(i) > maxCount) { 
                maxCount = h1.get(i); // Update max frequency
                maxElement = i;       // Update corresponding element
            }
        }
        return maxElement!=0?maxElement:-1; // Return the element with the highest frequency
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2, 1, 1, 3, 3, 3, 3, 3, 3};
        int d = max(arr);
        System.out.println(d); // Prints the majority element
    }
}
