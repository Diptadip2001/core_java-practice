package com.practice.coding;

import java.util.HashMap;
import java.util.Map;

public class OccurenceCount {
    public static void occurrence(int arr[]) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        // Count occurrences of each element
        for (int i : arr) {
            h1.put(i, h1.getOrDefault(i, 0) + 1);
        }

        // Find the largest and second largest occurrence
        for (Map.Entry<Integer, Integer> k : h1.entrySet()) {
            int freq = k.getValue();
            if (freq > max) {
                secondMax = max;  // Update second max
                max = freq;       // Update max
            } else if (freq > secondMax && freq < max) {
                secondMax = freq; // Update second max when applicable
            }
        }

        System.out.println("Most frequent count: " + max);
        System.out.println("Second most frequent count: " + (secondMax == Integer.MIN_VALUE ? "No second largest occurrence" : secondMax));
    }

    public static void main(String[] args) {
        int arr[] = {1, 1, 1, 2, 2, 3, 4, 45, 45, 45}; // Example with multiple frequencies
        occurrence(arr);
    }
}