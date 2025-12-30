package com.jspider.practice;

import java.util.Comparator;

public class IdCompararor implements Comparator<Employee>{
	public int compare(Employee e1,Employee e2) {
		return e1.id.compareTo(e2.id);
	}

}
