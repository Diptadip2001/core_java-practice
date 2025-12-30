package com.jspider.Object;

public class MainClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1=new Employee("Ramesh","TCS",28500);
		Employee e2=new Employee("Suresh","Wipro",46500);
		Employee e3=new Employee("Mahesh","TCS",28500);
		Employee e4=new Employee("Ganesh","Infosys",34675);
		Employee e5=new Employee("Kamlesh","TCS",31500);
		Employee emp[]= {e1,e2,e3,e4,e5};
		for(Employee emp1:emp) {
		
			System.out.println(emp1.toString());
		}
	}

}
