package com.constructor;

class Employee{
	int id;
	String ename,dept;
	
	Employee(int id,String ename,String dept){
		this.id=id;
		this.ename=ename;
		this.dept=dept;
	}
}
public class ParaConst {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee e1=new Employee(101,"john","salesman");
		System.out.println(e1.id+" "+e1.ename+" "+e1.dept);
		
		Employee e2=new Employee(102,"joe","cleark");
		System.out.println(e2.id+" "+e2.ename+" "+e2.dept);
	}

}
