package com.practice.coding;

import java.util.Comparator;

public class SalaryCompare implements Comparator<Employee>{

	public int compare(Employee e1,Employee e2) {
		return e1.salary.compareTo(e2.salary);
	}
}
