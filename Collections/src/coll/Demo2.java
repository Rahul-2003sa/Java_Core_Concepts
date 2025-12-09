package coll;
import java.util.*;
public class Demo2 {
	public static void main(String args[]) {
		ArrayList al=new ArrayList();
		al.add(100);
		al.add(200);
		al.addFirst(1000);
		al.addLast(50);
		al.add(200);
		al.add(100);
		al.contains(200);
		System.out.println(al);
		Collections.sort(al);
		System.out.println(al);
		Collections.reverse(al);
		System.out.println(al);
		
		System.out.println("-----------------------------------");
		
		LinkedList a=new LinkedList();
		a.add(100);
		a.add(200);
		a.addFirst(1000);
		a.addLast(50);
		a.add(200);
		a.add(100);
		al.contains(200);
		System.out.println(a);
		Collections.sort(a);
		System.out.println(a);
		Collections.reverse(a);
		System.out.println(a);
		
		TreeSet b=new TreeSet<>();
		b.addAll(a);
		System.out.println(b);
	}
}
