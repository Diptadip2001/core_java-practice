package Collection;

import java.util.ArrayList;

public class MainClass5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1=new Employee(1,"Ramesh",10000.00,1.5);
		Employee emp2=new Employee(2,"Somesh",15000.00,1.2);
		Employee emp3=new Employee(3,"Jaggesh",18000.00,1.1);
		Employee emp4=new Employee(4,"Suresh",11000.00,1.3);
		Employee emp5=new Employee(5,"Paresh",19000.00,1.6);
		ArrayList<Employee>al=new ArrayList<Employee>();
		al.add(emp1);
		al.add(emp2);
		al.add(emp3);
		al.add(emp4);
		al.add(emp5);
		System.out.println("The total employee details are:");
		System.out.println("==============================");
		System.out.println("Empid"+"    "+"Name"+"\t"+"Salary"+" \t "+"Experience");
		System.out.println("==============================");
	
		for(Employee e:al) {
			System.out.println(e.getEmpid()+"\t"+e.getName()+"\t"+e.getSalary()+"\t  "+e.getExp());
		}
		System.out.println("==============================");

	}

}
