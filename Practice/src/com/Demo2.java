package com;

class Rectangle{
	int length;
	int breadth;
	Rectangle(int length,int breadth){
		this.length=length;
		this.breadth=breadth;
	}
	void area() {
		int res=length*breadth;
		System.out.println("The Area of the Rectangle is ::"+res);
	}
}
public class Demo2 {
	public static void main(String[] args) {
		Rectangle r1=new Rectangle(10,20);
		Rectangle r2=new Rectangle(20,30);
		r1.area();
		r2.area();
		
	}

}
