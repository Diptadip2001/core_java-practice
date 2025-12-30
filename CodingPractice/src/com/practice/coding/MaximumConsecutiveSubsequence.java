package com.practice.coding;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MaximumConsecutiveSubsequence {
    public static ArrayList<Integer> maximum(int arr[]) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : arr) {
            set1.add(num);
        }
        ArrayList<Integer> maxSequence = new ArrayList<>();
        for (int num : arr) {
            if (!set1.contains(num - 1)) { // Check for the start of a new sequence
                List<Integer> currseq = new ArrayList<>();
                int currelem = num;
                while (set1.contains(currelem)) {
                    currseq.add(currelem);
                    currelem++;
                }
                if (currseq.size() > maxSequence.size()) {
                    maxSequence = new ArrayList<>(currseq);
                }
            }
        }
        return maxSequence;
    }

    public static void main(String[] args) {
        int arr[] = {100, 4, 3, 5, 2, 1};
        ArrayList<Integer> al = maximum(arr);
        System.out.println(al);
    }
}
