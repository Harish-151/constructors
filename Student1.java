package com.constructor;
class Student12{
	int Student_id;
	String Student_name;
	int grade;
	
Student12(){
	super();
	Student_id=121;
	Student_name="Harish";
	grade = 4;
}
Student12(int Student_id, String Student_name, int grade){
	super();
	this.Student_id=Student_id;
	this.Student_name=Student_name;
	this.grade=grade;
}
void disp() {
	
	System.out.println("Student id is "+Student_id);
	System.out.println("Student name is "+Student_name);
	System.out.println("Grade is "+grade);
}
}

public class Student1 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student12 s1=new Student12();
		s1.disp();
		Student12 s2=new Student12(101,"Bharath",4);
		s2.disp();
	}

}
