package com.mycode;

import java.util.HashSet;
import java.util.Set;

public class sortByrank {
    public static int[] sortRank(int arr[]) {
        int arr1[] = new int[arr.length];
        int n = arr.length;

        // Iterate through each element of the array to calculate rank
        for (int i = 0; i < n; i++) {
            Set<Integer> s = new HashSet<>(); // Clear set for each element
            // Check how many elements are smaller than arr[i]
            for (int j = 0; j < n; j++) {
                if (arr[j] < arr[i]) {
                    s.add(arr[j]); // Add smaller elements to the set
                }
            }
            // Rank is size of set (number of distinct smaller elements) + 1
            int rank = s.size() + 1;
            arr1[i] = rank; // Assign rank to corresponding position in arr1
        }

        return arr1;
    }

    public static void main(String[] args) {
        int arr[] = {20, 15, 26, 2, 98, 6};
        int arr1[] = sortRank(arr);
        // Print the rank array
        for (int i : arr1) {
            System.out.print(i + " ");
        }
    }
}
