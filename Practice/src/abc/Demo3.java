package abc;
//Create a base class Shape with a method area() that prints "Area of shape"
//Create a subclass Circle with radius and override area() to print the circle’s area.

//Test by creating a Circle object and calling area()

class Shape {
	void area() {
		System.out.println("Area of shape");
	}
}
class Circle extends Shape{
	int radius;
	Circle(int radius){
		this.radius=radius;
	}
	void area() {
		System.out.println("Area of circle "+2*radius*radius);
	}
}
public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle c1=new Circle(12);
		c1.area();
		

	}

}
