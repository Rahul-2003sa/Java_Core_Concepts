package abc;

class Vehicle{
	void start() {
		System.out.println("The Vehicle is Running");
	}
}
class Car extends Vehicle{
	void fuel() {
		System.out.println("car is Fueled");
	}
}
class Tesla extends Car{
	void charge() {
		System.out.println("Tesla is charging");
	}
}
public class Demo2 {
	public static void main(String args[]) {
		Tesla t=new Tesla();
		t.charge();
		t.fuel();
		t.start();
	}
}
