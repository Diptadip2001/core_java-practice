package com.mycode;

import java.util.Scanner;

public class Quadratic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the coefficient of x^2 (a): ");
	        double a = scanner.nextDouble();

	        System.out.print("Enter the coefficient of x (b): ");
	        double b = scanner.nextDouble();

	        System.out.print("Enter the constant term (c): ");
	        double c = scanner.nextDouble();

	        double delta = b * b - 4 * a * c;

	        if (delta > 0) {
	            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
	            double root2 = (-b - Math.sqrt(delta)) / (2 * a);
	            System.out.println("Two real roots: " + root1 + " and " + root2);
	        } else if (delta == 0) {
	            double root = -b / (2 * a);
	            System.out.println("One real root: " + root);
	        } else {
	            System.out.println("No real roots");
	        }

	}

}
