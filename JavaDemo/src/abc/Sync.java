package abc;

class Person implements Runnable{
	public synchronized void run() {
		for(int i=0;i<5;i++) {
			try {
				System.out.println(Thread.currentThread().getName()+" : "+i);
				Thread.sleep(1000);
			}
			catch(Exception e) {}
		}
	}
}



public class Sync {
	public static void main(String args[]) {
		Person p =new Person();
		Thread p1=new Thread(p);p1.setName("Bharath");
		Thread p2=new Thread(p);p2.setName("Abdual");
		p1.start();p2.start();
	}
}
