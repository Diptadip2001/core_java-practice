package com.mycode;
import java.util.Scanner;
public class PowerOf2 {
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	int n=sc.nextInt();
//    	if (args.length != 1) {
//            System.out.println("Usage: java PowerOf2 n");
//            return;
//        }

       

        if (n < 0) {
            System.out.println("n must be non-negative.");
            return;
        }

        int power = 1;
        while (power <= Math.pow(2, n)) {
            System.out.println(power);
            power *= 2;
        }
    }
}
