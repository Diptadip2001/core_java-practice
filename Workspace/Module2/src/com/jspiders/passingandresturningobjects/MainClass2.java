package com.jspiders.passingandresturningobjects;

import java.util.Scanner;

class Employee{
	int eid;
	double ctc;
	Employee(int eid,double ctc){
		this.eid=eid;
		this.ctc=ctc;
	}
	
}
class EmployeeHelper{
	static void displayEmployeeInfo(Employee e) {
		if(e!=null) {
			System.out.println("Eid: "+e.eid+" CTC "+e.ctc);
		}
	}
	static Employee createEmployee() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter eid");
		int eid=sc.nextInt();
		System.out.println("Enter CTC:");
		double ctc=sc.nextDouble();
		Employee e=new Employee(eid, ctc);
			return e;
		
	}
}
public class MainClass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1=EmployeeHelper.createEmployee();
		EmployeeHelper.displayEmployeeInfo(e1);

	}

}
