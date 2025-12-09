package coll;

import java.util.*;

public class Demo1 {
      public static void main(String args[]) {
    	  ArrayList al=new ArrayList(5);
    	  al.add(100);
    	  al.add(200);
    	  al.add(300);
    	  al.add(400);
    	  al.add(500);
    	  al.add(600);
    	  System.out.println(al);
    	  Iterator I=al.iterator();
    	  while(I.hasNext()) {
    		  System.out.println(I.next());
    	  }
    	  
      } 
}
