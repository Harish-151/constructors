package com.constructor;
class Book{
	String title;
	String Author;
	Double Price;	
Book() {
	title="SQL";
	Author="Ronald boycee";
	Price=400.0;
}
Book(String title,String Author) {
	this.title=title;
	this.Author=Author;
}
Book(String title , String Author ,Double Price) {
	this.title=title;
	this.Author=Author;
	this.Price=Price;
}
void disp(){
	System.out.println("title name is :" +title);
	System.out.println("Author name is :"+Author);
	System.out.println("Price is :"+Price);
	System.out.println(" ");
}
}
public class Book1 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b1=new Book();
		b1.disp();
		
		Book b2=new Book ("DSA","James");
		b2.disp();
		
		Book b3=new Book("JAVA","James Gosling",500.0);
		b3.disp();
	}
}