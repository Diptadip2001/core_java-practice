package com.jspider.nonmutalcomparataor;

import java.util.Comparator;

public class SalaryComaparator implements Comparator<Employee>{
public int compare(Employee e1,Employee e2) {
	return e1.Salary.compareTo(e2.Salary);
}
}
