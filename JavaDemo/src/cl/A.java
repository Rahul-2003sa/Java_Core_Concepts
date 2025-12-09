package cl;



class Demo{
	Demo(){
		System.out.println("This is constructor");
	}
	void display() {
		System.out.println("this is Method");
	}
	
}
class Subdemo{
	public void displ() {
		System.out.println("heeloo");
	}
}
public class A{
  public static void main(String args[]) {
	 
	 Subdemo s=new Subdemo();
	 s.displ();
  }
}
