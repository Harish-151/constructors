package com.constructor;
class Dog{
	String name;
	String color;
	
void dog(String name,String color) {
	this.name=name;
	this.color=color;
}
}
public class Dog1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d = new Dog();
		d.dog("Huskey", "White");
		System.out.println("dog name is "+d.name);
		System.out.println("dog color is "+d.color);
	}
}
