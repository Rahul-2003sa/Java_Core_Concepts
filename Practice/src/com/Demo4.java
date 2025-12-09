package com;


class Calculator{
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
}
public class Demo4 {
	public static void main(String args[]) {
		Calculator c=new Calculator();
		System.out.println("The sum is ::"+c.add(12, 20));
		System.out.println("The sum is ::"+c.add(12, 20,30));
		
	}
}
