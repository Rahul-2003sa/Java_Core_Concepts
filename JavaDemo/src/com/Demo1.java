package com;
import java.util.Scanner;
class Emp{
	Scanner sc = new Scanner(System.in);
	int uid, age;
	String name;
	Emp(){
		System.out.println("ENter ID :");   uid= sc.nextInt();
		System.out.println("ENter Name :"); name= sc.next();
		System.out.println("ENter AGE :");  age = sc.nextInt();
	}
	
}
class Clerk extends Emp{
	double salary=25000;
	String desig="CLEKR";
	
	void dispay() {
		System.out.println("===============");
		System.out.println(uid + " : "+name +" : "+ age + " : " +salary + " : "+desig );
	}
	void raisesalary() {
		salary += 50000;
		System.out.println("salary is:: "+salary);
	}
}
class Tester extends Emp{
	double salary=40000;
	String desig="Tester";

	void dispay() {
		System.out.println("===============");
		System.out.println(uid + " : "+name +" : "+ age + " : " +salary + " : "+desig );
	}
	void raisesalary() {
		salary += 100000;
		System.out.println("salary is:: "+salary);
	}
}
class Developer extends Emp
{
	double salary=70000;
	String desig="Developer";
	
	void dispay() {
		System.out.println("===============");
		System.out.println(uid + " : "+name +" : "+ age + " : " +salary + " : "+desig );
	}
	void raisesalary() {
		salary += 150000;
		System.out.println("salary is:: "+salary);
	}
}
class Manager extends Emp
{
	double salary=90000;
	String desig="Manager";
	
	void dispay() {
		System.out.println("===============");
		System.out.println(uid + " : "+name +" : "+ age + " : " +salary + " : "+desig );
	}
	void raisesalary() {
		salary += 350000;
		System.out.println("salary is:: "+salary);
	}
}

public class Demo1 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int ch1,ch2=0;
		Clerk c = null;
		Developer d = null;
		Tester t = null;
		Manager m = null;
		do {
			System.out.println("1 ) Create ");
			System.out.println("2 ) Display ");
			System.out.println("3 ) Raise Salary");
			System.out.println("4 ) Exit ");
			ch1=sc.nextInt();
			if(ch1==1) {
				do {
					System.out.println("	1 ) Clerk  ");
					System.out.println("	2 ) Developer ");
					System.out.println("	3 ) Tester  ");
					System.out.println("	4 ) Manager ");
					System.out.println("	5 ) Exit ");
					ch2=sc.nextInt();
					if(ch2==1) {
						c = new Clerk();
					}
					if(ch2==2) {
						 d = new Developer();
					}
					if(ch2==3) {
						 t = new Tester();
					}
					if(ch2==4) {
						 m = new Manager();
					}
					
				}while(ch2!=5);
			}
			
			if(ch1==2) {
				do {
					System.out.println("	1 ) Clerk  ");
					System.out.println("	2 ) Developer ");
					System.out.println("	3 ) Tester  ");
					System.out.println("	4 ) Manager ");
					System.out.println("	5 ) Exit ");
					ch2=sc.nextInt();
					if(ch2==1) {
						c.dispay();
					}
					if(ch2==2) {
						d.dispay();
					}
					if(ch2==3) {
						t.dispay();
					}
					if(ch2==4) {
						m.dispay();
					}
					
				}while(ch2!=5);
			}
			if(ch1==3) {
				do {
					System.out.println("	1 ) Clerk  ");
					System.out.println("	2 ) Developer ");
					System.out.println("	3 ) Tester  ");
					System.out.println("	4 ) Manager ");
					System.out.println("	5 ) Exit ");
					ch2=sc.nextInt();
					if(ch2==1) {
						c.raisesalary();
						System.out.println("Salary raised");
					}
					if(ch2==2) {
						c.raisesalary();
						System.out.println("Salary raised");
					}
					if(ch2==3) {
						c.raisesalary();
						System.out.println("Salary raised");
					}
					if(ch2==4) {
						c.raisesalary();
						System.out.println("Salary raised");
					}
					
				}while(ch2!=5);
			}
			if(ch1==4) {
				System.out.println("Thank you.....!");
				System.exit(0);
			}
		}while(ch1!=3);
	
	}
}




