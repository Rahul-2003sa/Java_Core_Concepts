package abc;

class Student{
	int roll;
	String name;
	int age;
	Student(int roll,String name,int age){
		this.roll=roll;
		this.name=name;
		this.age=age;
	}
	public String toString() {
		return "The Student name is "+name+"roll "+roll+"and his age :"+age;
	}
}

public class Demo5 {
	public static void main(String args[]) {
		Student[] s=new Student[3];
		s[0]=new Student(101,"Rahul",22);
		s[1]=new Student(102,"Raj",23);
		s[2]=new Student(103,"Ramesh",24);
		
		for(Student it:s) {
			System.out.println(it);
		}
		
	}
}
