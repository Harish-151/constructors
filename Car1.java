package com.constructor;

public class Car1 {
	String make;
	String model;
	int year;
	
	Car1(String make ,String model, int year){
		this.make=make;
		this.model=model;
		this.year=year;
	}
	Car1() {
		this("unknown make","unkown model",2000);
	}

	public static void main(String[] args) {
		
		Car1 c=new Car1("factory","top",2018);
		System.out.println(c.make+" "+c.model+" "+c.year);
		Car1 c1=new Car1();
		System.out.println(c1.make+" "+c1.model+" "+c1.year);
	}
}
