package Collection;

public class Employee {
	private int empid;
	private String name;
	private double salary;
	private double exp;
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getExp() {
		return exp;
	}
	public void setExp(double exp) {
		this.exp = exp;
	}
	Employee(int empid,String name,double salary,double exp){
		this.empid=empid;
		this.name=name;
		this.salary=salary;
		this.exp=exp;
		
	}
	
	

}
