package com;

class Drawing{
	public void draw() {
		System.out.println("Drawing.........");
	}
	public void draw(int a) {
		System.out.println("Drawing the circle:: "+2*a*a);
	}
	public void draw(int l,int b) {
		System.out.println("Drawing the rectangle:: "+(l+b));
	}
}

class Three extends Drawing{
	public void draw() {
		System.out.println("Drawing 3d.....");
	}
	public void draw(int a) {
		System.out.println("Drawing 3d circle....."+2*a*a);
	}
	public void draw(int l,int b) {
		System.out.println("Drawing 3d rectangle....."+(l+b));
	}
}

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("..................................");
		System.out.println("Drawing 2D Images..................");
		Drawing D=new Drawing();
		D.draw();
		D.draw(100);
		D.draw(20, 30);
		System.out.println("..................................");
		System.out.println("Drawing 3D Images..................");
		Three t=new Three();
		t.draw();
		t.draw(1000);
		t.draw(200, 300);

	}

}
