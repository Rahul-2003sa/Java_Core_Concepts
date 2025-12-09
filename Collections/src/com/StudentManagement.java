package com;
import java.util.*;


class StudentDetails{
	int rollno;
	String name;
	int age;
	String dept;
	StudentDetails(int rollno,String name,int age,String dept){
		this.rollno=rollno;
		this.name=name;
		this.age=age;
		this.dept=dept;
	}
	void display() {
		System.out.println("The Student ROLL is"+rollno+"NAme is "+name+"and his age is"+age+"the department is"+dept);
	}
	
	public String toString() {
		return "The Stduent name is "+name+"roll no is"+rollno+"age is "+age+"the department is"+dept;
	}
}


public class StudentManagement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<StudentDetails> Arr=new ArrayList<StudentDetails>();
		Arr.add(new StudentDetails(101,"RAhul",23,"IT"));
		Arr.add(new StudentDetails(102,"Bharat",21,"CSE"));
		Arr.add(new StudentDetails(103,"Thilak",22,"ECE"));
		Arr.add(new StudentDetails(104,"Varun",24,"IT"));
		
		for(StudentDetails it:Arr) {
			it.display();
		}
		System.out.println("--------------------------------------");
		for(StudentDetails it:Arr) {
			System.out.println(it);;
		}
		System.out.println("--------------------------------------"); 
		Iterator it=Arr.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		while(true) {
			System.out.println("Want to search or delete ?");
			System.out.println("1.Search 2.Update  3.Exit 4.display");
			Scanner sc=new Scanner(System.in);
			int choice=sc.nextInt();
			boolean found=false;
			if(choice==1) {
				System.out.print("ENter ID::");
				int id=sc.nextInt();
				for(StudentDetails i:Arr) {
					if(i.rollno==id) {
						System.out.println("Student opted in the college");
						found=true;
					}
				}
				if(!found) {
					System.out.println("Student is not opted");
				}
			}
			if(choice==2) {
				boolean up=false;
				System.out.println("Enter the Id ::");
				int uid=sc.nextInt();
				for(StudentDetails st:Arr) {
					if(st.rollno==uid) {
						up=true;
						sc.nextLine();
						System.out.println("Enter name");st.name=sc.nextLine();
						System.out.println("Enter age");st.age=sc.nextInt();
						System.out.println("Enter course");st.dept=sc.next();
						break;
					}
				}
				if(!up) {
					System.out.println("Student data not found");
				}
			}
			if(choice==4) {
				for(StudentDetails ii:Arr) {
					ii.display();
				}
			}
			if(choice==3) {
				System.out.println("Thank you..........");
				System.exit(0);
			}
			
		}
	}

}
