package com;

@FunctionalInterface
interface Bank1{
	void deposit();
}
interface sbi{
	void add();
	void sub();
}
interface sbh extends sbi,Bank1{
	
}
public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}

}
