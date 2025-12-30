package com.mycode;

import java.util.HashMap;

public class CommonElementsinArray {
public static void common(int arr[][]) {
	int n=arr[0].length;
	int m=arr.length;
	HashMap<Integer, Integer>h1=new HashMap<>();
	for(int i=0;i<arr[0].length;i++) {
		h1.put(arr[0][i], 1);
	}
	for(int i=1;i<m;i++) {
		for(int j=0;j<n;j++) {
			if(h1.get(arr[i][j])!=null && h1.get(arr[i][j])==i) {
				h1.put(arr[i][j], i+1);
				if(i==arr.length-1) {
					System.out.print(arr[i][j]+" ");
				}
			}
		}
	}
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int mat[][] = 
			{ 
				{1, 2, 1, 4, 8}, 
				{3, 7, 8, 5, 1}, 
				{8, 7, 7, 3, 1}, 
				{8, 1, 2, 7, 9}, 
			}; 

			common(mat); 
		} 

	

}
