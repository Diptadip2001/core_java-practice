package com.accenture.coding;

public class Program1 {
	public static double[] whofinished(double times[]) {
		double max=Double.MAX_VALUE;
		if(times.length==0) {
			return new double[] {-1,0};
		}
		double sum=0;
		double average=0.0;
		for(double i:times) {
			sum+=i;
		}
		average=sum/times.length;
		for(double i:times) {
			if(i<max) {
				max=i;
			}
		}
		return new double[] {average,max};
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 double[] results = whofinished(new double[]{12.5, 10.0, 11.2, 13.3});
	        System.out.println("First Place Time: " + results[0] + ", Average Time: " + results[1]);

	}

}
