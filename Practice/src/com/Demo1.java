package com;

class Student{
	String name;
	int roll;
	int marks;
	Student(String name,int roll,int marks){
		this.name=name;
		this.roll=roll;
		this.marks=marks;
	}
	void display() {
		System.out.println("The Student name is"+name+"and his roll"+roll+"and marks are"+marks);
	}
}
public class Demo1 {
	public static void main(String args[]) {
		Student s1=new Student("Rahul",218,99);
		Student s2=new Student("Chandru",220,68);
		s1.display();
		s2.display();
		
	}
}
