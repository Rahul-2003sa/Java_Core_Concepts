package com;

public class Demo2 {
	public int Mul(int a,int b) {
		return a*b;
	}
	public int div(int a,int b) {
		return a/b;
	}
	public static void main(String args[]) {
		Demo2 d=new Demo2();
		System.out.println(d.Mul(20, 10));
		System.out.println(d.div(20, 10));
	}
}
