package com.constructor;
class Cat {
	String name;
	int age;

void cat(){
	name="unknown";
	age=0;
}
}
public class Cat1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat c=new Cat();
		c.cat();
		System.out.println("cat name is "+c.name);
		System.out.println("cat age is "+c.age);
	}
	}
