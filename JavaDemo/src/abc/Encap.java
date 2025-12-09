package abc;

class Demo{
	private int id;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	private String name;
}


public class Encap {
    public static void main(String args[]) {
    	Demo d=new Demo();
    	d.setId(101);
    	d.setName("Thilaak");
    	System.out.println(""+d.getName()+" "+d.getName());
    }
}
