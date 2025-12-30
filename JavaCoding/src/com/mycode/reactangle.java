package com.mycode;

public class reactangle {
	double length;
	double breadth;
	public void setDim(double length,double breath) {
		this.length=length;
		this.breadth=breath;
		
	}
	public double getArea() {
		return length*breadth;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		reactangle r=new reactangle();
		reactangle r1=new reactangle();
		r.setDim(15, 12);
		r1.setDim(18, 12);
		double area1=r.getArea();
		double area2=r1.getArea();
		if(area1>area2) {
			System.out.println("area1 is bigger in size" );
		}
		else if(area1<area2) {
			System.out.println("area2 is bigger in size" );
		}
		else {
			System.out.println("Both area have same size");
		}
		System.out.println(r.getArea());
		System.out.println(r1.getArea());
		
		

	}

}
