package com.constructor;

class Student{
	String name;
	int age;
	float height;
	
	void setData(String n,int a,float h ) {
		name=n;
		age=a;
		height=h;
	}
}
public class Defalut {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s=new Student();
		System.out.println(s.name);
		System.out.println(s.age);
		System.out.println(s.height);
		

	}

}
