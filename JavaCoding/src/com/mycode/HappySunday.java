package com.mycode;

import java.util.HashMap;

public class HappySunday {
	public static int happySunday(String startday,int days) {
		HashMap<String,Integer>h1=new HashMap<>();
		h1.put("Sunday", 0);
		h1.put("Monday", 1);
		h1.put("Tueday", 2);
		h1.put("Wednesday", 3);
		h1.put("Thursday", 4);
		h1.put("Friday", 5);
		h1.put("Saturday", 6);
		int sudayremaining=h1.get(startday);
		int daystofirstsunday=(7-sudayremaining)%7;
		if(sudayremaining==0) {
			int nextsunday=7;
		}
		if(daystofirstsunday>days) {
			return 0;
		}
		int remainingdays=days-daystofirstsunday;
		int sundays=1+(remainingdays/7);
		return sundays;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String startDay = "Monday"; 
        int days = 13;          

        
        int result = happySunday(startDay, days);

        
        System.out.println(result);

	}

}
