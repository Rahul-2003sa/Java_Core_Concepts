package coll;
import java.util.*;
public class Demo4 {
    public static void main(String args[]) {
        System.out.println("---------------TreeSet--------------------");
        TreeSet<Integer> tset = new TreeSet<>();
        tset.add(100);
        tset.add(20);
        tset.add(33);
        tset.add(14);
        tset.add(25);
        tset.add(36);
        System.out.println("printing full set");
        System.out.println(tset);
        System.out.println("iterating using for-each");
        for (Integer it : tset) {
            System.out.println(it);
        }
        System.out.println("iterating using iterator");
        Iterator<Integer> it = tset.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("---------------LinkedHashSet-----------------------");
        LinkedHashSet<Integer> lhset = new LinkedHashSet<>();
        lhset.add(100);
        lhset.add(20);
        lhset.add(33);
        lhset.add(14);
        lhset.add(25);
        lhset.add(36);
        System.out.println("printing full set");
        System.out.println(lhset);
        System.out.println("iterating using for-each");
        for (Integer it2 : lhset) {
            System.out.println(it2);
        }
        System.out.println("iterating using iterator");
        Iterator<Integer> it2 = lhset.iterator();
        while (it2.hasNext()) {
            System.out.println(it2.next());
        }

        System.out.println("---------------HashSet-----------------------");
        HashSet<Integer> hset = new HashSet<>();
        hset.add(100);
        hset.add(20);
        hset.add(33);
        hset.add(14);
        hset.add(25);
        hset.add(36);
        System.out.println("printing full set");
        System.out.println(hset);
        System.out.println("iterating using for-each");
        for (Integer it3 : hset) {
            System.out.println(it3);
        }
        System.out.println("iterating using iterator");
        Iterator<Integer> it3 = hset.iterator();
        while (it3.hasNext()) {
            System.out.println(it3.next());
        }
    }
}

