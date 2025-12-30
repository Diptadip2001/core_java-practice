package com.Test;

public class Armstrong {
    public static boolean isArmStrong(int n) {
        int temp = n;
        int sum = 0;
        int len = String.valueOf(n).length();
        
        while (temp > 0) {
            int rem = temp % 10;
            sum += Math.pow(rem, len);
            temp /= 10;
        }
        
        return n == sum;
    }

    public static void main(String[] args) {
        int n = 175;
        System.out.println(isArmStrong(n));  

        
        int armstrongNumber = 153;
        System.out.println(isArmStrong(armstrongNumber));  
    }
}
