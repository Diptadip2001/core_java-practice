package com.mycode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class duplicateElement {
	public static ArrayList<Integer> duplicate(int arr[]) {
		ArrayList<Integer>arr1=new ArrayList<>();
		
		HashMap<Integer, Integer>h1=new HashMap<>();
		for(int i:arr) {
			if(h1.containsKey(i)) {
				h1.put(i, h1.get(i)+1);
			}
			else {
				h1.put(i, 1);
			}
		}
		for(Map.Entry<Integer, Integer>entry:h1.entrySet()) {
			if(entry.getValue()>1) {
				arr1.add(entry.getKey());
//				System.out.print(entry.getKey()+" ");
			}
		}
		return arr1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,1,2,3,4,4,5,6,7};
		System.out.println(duplicate(arr));

	}

}
