package com.mycode;
import java.util.InputMismatchException;
import java.util.Scanner;
public class checkTheSeason {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the correct number");
		int n;
		do {
			System.out.println("Enter the correct month number beetween 1 & 12");
			try {
				 n=sc.nextInt();
				if(n<1 || n>12) {
					throw new IllegalArgumentException("Invalid month number. Please enter a number between 1 and 12.");
				}
				break;
			}
			catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
                sc.nextLine(); 
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
		
		
		switch(n) {
		case 2: 
		case 3:
			System.out.println("Vasnata");
			break;
		
		case 4: 
		case 5:{
			System.out.println("Grishma/Summer");
			break;
		}
		case 6: 
		case 7:
			System.out.println("Monsoon/rainy");
			break;
		
		case 8:
		case 9:
			System.out.println("Sharada");
			break;
		
		case 10:
		case 11:
			System.out.println("Hemanta");
			break;
		default:
			System.out.println("Sisira/Hemanta");
			break;
		
		}
	}

}
