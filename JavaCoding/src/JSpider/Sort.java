package JSpider;

import java.util.Arrays;

public class Sort {
	public static int[]sort(int arr[]){
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]>arr[i+1]) {
				int temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
			}
		}
		return arr;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr1[]= {5,4,1,2};
		System.out.println(Arrays.toString(sort(arr1)));

	}

}
