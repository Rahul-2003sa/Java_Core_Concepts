package com;
class Employee{
	private int Id;
	private String name;
	private Double salary;
	void setId(int Id) {
		this.Id=Id;
	}
	void setName(String name) {
		this.name=name;
	}
	void setSalary(Double salary) {
		this.salary=salary;
	}
	int getId() {
		return Id;
	}
	String getName() {
		return name;
	}
	Double getSalary() {
		return salary;
	}
	
}
public class Demo5 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee();
		e.setId(12);
		e.setName("Raj");
		e.setSalary(767123.323);
		System.out.println("ID: " + e.getId());
		System.out.println("Name: " + e.getName());
		System.out.println("Salary: " + e.getSalary());

		
	}

}
