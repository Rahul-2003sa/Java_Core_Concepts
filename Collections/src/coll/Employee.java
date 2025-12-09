package coll;
import java.util.*;

class Details{
	int id;
	String name;
	int age;
	String design;
	Details(int id,String name,int age,String design){
		this.id=id;
		this.name=name;
		this.age=age;
		this.design=design;
	}
	 public String toString() {
	        return "Id: " + id + ", Name: " + name + ", Age: " + age + ", Designation: " + design;
	 }
	 void display() {
	        System.out.println("Id: " + id + ", Name: " + name + ", Age: " + age + ", Designation: " + design);
	    }
}
public class Employee {
	public static void main(String[] args) {
		LinkedHashMap<Integer,Details>mpp=new LinkedHashMap<>();
		mpp.put(101,new Details(121,"Rahul",22,"SDE"));
		mpp.put(102,new Details(122,"Raj",21,"QA"));
		mpp.put(103,new Details(123,"Ram",24,"Developer"));
		mpp.put(104,new Details(124,"Rajesh",32,"Tester"));
		System.out.println(mpp);
		mpp.remove(104);
		System.out.println("updatedList....................");
		Set st=mpp.entrySet();
		Iterator it=st.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		 for (Integer empId : mpp.keySet()) {
	            System.out.println(mpp.get(empId));
	     }
		 System.out.println("-----------------------------------------");
		 for(Map.Entry<Integer,Details> itt:mpp.entrySet()) {
			 System.out.println("  "+itt.getKey()+"-->"+itt.getValue());
			 
		 }
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter ID to search the employyee:::");
		 int Eid=sc.nextInt();
		 if(searchEmployee(mpp,Eid)) {
			 System.out.println("Employee Found");
		 }else {
			 System.out.println("Not found");
		 }}
		 static boolean searchEmployee(LinkedHashMap<Integer,Details>mpp,int Eid) {
			 if(mpp.containsKey(Eid)) {
				 System.out.println("The Employee details are found");
				 mpp.get(Eid).display();
				 return true;
			 }
			 else {
				 return false;
			 }
		 }
	

}
