package stat;


abstract class Stats{
	Stats(){
		System.out.println("This is constructor");
	}
	void display() {
		System.out.println("this is Method");
	}
	abstract public void displ();
}
class Subdemo{
	public void displ() {
		System.out.println("heeloo");
	}
}
public class Stat {
  public static void main(String args[]) {
	 
	 Subdemo s=new Subdemo();
	 s.displ();
  }
}
