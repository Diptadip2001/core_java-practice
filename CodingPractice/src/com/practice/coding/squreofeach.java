package com.practice.coding;

import java.util.Arrays;

public class squreofeach {

    public static void main(String[] args) {
        int arr[] = {1, 4, 2, 5, 3};
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * arr[i];
        }
        System.out.println(Arrays.toString(arr));
    }
}
