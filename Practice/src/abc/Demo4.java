package abc;

//Create a class Counter with:
//Static variable count
//Constructor that increments count whenever a new object is created
//Method displayCount() to print the value of count

class Counter{
	static int count=0;
	Counter(){
		count++;
	}
}
public class Demo4 {
	public static void main(String args[]) {
		Counter c1=new Counter();
		Counter c2=new Counter();
		Counter c3=new Counter();
		System.out.println("The count value is :: "+Counter.count);
	}
}
