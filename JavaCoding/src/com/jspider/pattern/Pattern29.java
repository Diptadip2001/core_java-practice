package com.jspider.pattern;

public class Pattern29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int i = 0; i < 5; i++)
	    {
	        
	        for (int j =0; j<5-i-1; j++)
	        {
	            System.out.print(" ");
	        }
	       
	       
	        for(int j=0;j< 2*i+1;j++){
	            
	            System.out.print(j+1);
	        }
	        
//	        
//	         for (int j =0; j<5-i-1; j++)
//	        {
//	            System.out.print(" ");
//	        }
////	       


	        System.out.println();
	    }


	}

}
