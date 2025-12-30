package com.jspider.sort;

import java.util.ArrayList;
import java.util.Collections;

public class MainClass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SalaryComaparator s1=new SalaryComaparator();
		NameComparator n1=new NameComparator();
		IdComparator i1=new IdComparator();
		ArrayList<Employee>empList=new ArrayList<Employee>();
		
		
		Employee e1=new Employee(1012, "Ramesh", 35000.00);
		Employee e2=new Employee(1017, "Suresh", 45000.00);
		Employee e3=new Employee(1014, "Jaggesh",42000.00);
		Employee e4=new Employee(1015, "Mahesh", 48000.00);
		Employee e5=new Employee(1019, "Umesh",  46000.00);
		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		empList.add(e4);
		empList.add(e5);

		System.out.println("Id"+"\t"+"Name"+"\t"+"Salary"+"\t");
		System.out.println("-----------------------");
		for(Employee emp:empList) {
			System.out.println(emp.id+"\t"+emp.name+"\t"+emp.Salary);
		}
		
//		Collections.sort(empList,s1);
//		Collections.sort(empList,n1);
		Collections.sort(empList,i1);
		
		System.out.println("Id"+"\t"+"Name"+"\t"+"Salary"+"\t");
		System.out.println("-----------------------");
		for(Employee emp1:empList) {
			System.out.println(emp1.id+"\t"+emp1.name+"\t"+emp1.Salary);
		}
		
		

	}

	}


