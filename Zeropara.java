package com.constructor;
class Stud{
	String name;
	int age;
	float height;
	long phoneNumber;
	
	Stud(){
		name="Harish";
		age=21;
		height=5.7f;
		phoneNumber= 123456789l;
	}
}

public class Zeropara {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stud s=new Stud();
		System.out.println(s.name);
		System.out.println(s.age);
		System.out.println(s.height);
		System.out.println(s.phoneNumber);
	
	}

}
