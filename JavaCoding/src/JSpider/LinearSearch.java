package JSpider;
import java.util.Scanner;
public class LinearSearch {
	public static int linearSearch(int arr1[],int key) {
		
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]==key) {
				return i+1;
				
			}
		
		}
	return -1;
	}
		
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size the array");
		int n=sc.nextInt();
		int arr1[]= new int[n];
		for(int i=0;i<arr1.length;i++) {
			arr1[i]=sc.nextInt();
		}
		int key=sc.nextInt();
		int b=linearSearch(arr1, key);
		System.out.println(b);

	}

}
