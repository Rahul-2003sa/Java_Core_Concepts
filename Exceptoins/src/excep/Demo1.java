package excep;
import java.util.Scanner;
class A{
	Scanner sc=new Scanner(System.in);
	void display() {
		System.out.println("Enter the Age::");
		int age=sc.nextInt();
		if(age>60) {
			throw new MaxageException("Age should not be more than 60");
		}
		if(age<18) {
			throw new MinageException("Age should not be less than 18");
		}
		else {
			System.out.println("Name is Okay");
		}
	}
}
class MaxageException extends RuntimeException {
	MaxageException(String msg){
		super(msg);
	}
}
class MinageException extends RuntimeException {
	MinageException(String mse){
		super(mse);
	}
}
public class Demo1 {

	public static void main(String[] args) {                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           
		// TODO Auto-generated method stub
		try {
			A a=new A();
			a.display();
		}
		catch(MaxageException msg) {
			System.out.println(msg.getMessage()); 
		}
		catch(MinageException mse) {
			System.out.println(mse.getMessage());
		}

	}

}
