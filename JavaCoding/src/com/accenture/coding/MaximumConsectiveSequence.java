package com.accenture.coding;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class MaximumConsectiveSequence {

    public static List<Integer> maximumSequence(int[] arr) {
        HashSet<Integer> h1 = new HashSet<>();
        for (int num : arr) {
            h1.add(num);
        }

        List<Integer> maxSequence = new ArrayList<>();
        for (int num : arr) {
            if (!h1.contains(num - 1)) {
                List<Integer> currentSequence = new ArrayList<>();
                int currElement = num;

                while (h1.contains(currElement)) {
                    currentSequence.add(currElement);
                    currElement++;
                }

                if (currentSequence.size() > maxSequence.size()) {
                    maxSequence = currentSequence;
                }
            }
        }

        return maxSequence;
    }

    public static void main(String[] args) {
        int[] nums = {100, 4, 1, 2, 3, 10};
        List<Integer> maxSequence = maximumSequence(nums);
        System.out.println("The maximum consecutive sequence is: " + maxSequence);
    }
}


