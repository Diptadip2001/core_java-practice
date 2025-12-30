package com.Test;

class Demo {
    int id;
    String name;
    double salary;
    
    Demo(int id,String name,double salary){
    	this.id=id;
    	this.name=name;
    	this.salary=salary;
    	}
    public String toString() {
    	
    	return "Id is "+id+" name is "+name+" salary is "+salary;
    }
    public void print() {
        System.out.println("id is " + id + ", name is " + name + ", salary is " + salary);
    }
}

public class Employee {

    public static void main(String[] args) {
        Demo d1 = new Demo(10,"John",1000.50);
       
        Demo d2=new Demo(11,"Diptadip",50000.00);

        Demo[] e1= {d1,d2};
        for(int i=0;i<e1.length;i++) {
        	System.out.println(e1[i]);
        }
        
        
        
//
//        Object obj[] = new Object[3];
//        obj[0] = d1;
//        obj[1]=d2;
//        
//        
//
//        for (Object o : obj) {
//            if (o instanceof Demo) {
//               ((Demo) o).print();
//           }
//        }
   }
}

