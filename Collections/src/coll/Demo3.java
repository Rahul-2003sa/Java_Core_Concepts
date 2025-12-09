package coll;
import java.util.*;
public class Demo3 {
		public static void main(String args[]) {
		    System.out.println("---------------TreeMap--------------------");
			TreeMap<Integer,String> map=new TreeMap<>();
			map.put(100, "Abhi");
			map.put(20, "sai");
			map.put(33, "Abhi");
			map.put(14, "sai");
			map.put(25, "Abhi");
			map.put(36, "sai");
			System.out.println("printing full map");
			System.out.println(map);
			System.out.println("printing only keys");
			for (Integer it:map.keySet()) {
				System.out.println(it);
			}
			System.out.println("printing only values");
			for(String it:map.values()) {
				System.out.println(it);
			}
			System.out.println("printing full map using diff");
			for(Map.Entry<Integer, String> it: map.entrySet()) {
				System.out.println(it.getValue()+" "+it.getKey());
			}
			System.out.println("printing full map using set iterator");
			Set s=map.entrySet();
			Iterator i=s.iterator();
			while(i.hasNext()) {
				System.out.println(i.next());
			}
			System.out.println("---------------LinkedHashMAp-----------------------");
			LinkedHashMap<Integer,String> mapp=new LinkedHashMap<>();
			mapp.put(100, "Abhi");
			mapp.put(20, "sai");
			mapp.put(33, "Abhi");
			mapp.put(14, "sai");
			mapp.put(25, "Abhi");
			mapp.put(36, "sai");
			System.out.println("printing full map");
			System.out.println(mapp);
			System.out.println("printing full keys");
			for (Integer it:mapp.keySet()) {
				System.out.println(it);
			}
			System.out.println("printing full values");
			for(String it:mapp.values()) {
				System.out.println(it);
			}
			System.out.println("printing full map with diff method");
			for(Map.Entry<Integer, String> it: mapp.entrySet()) {
				System.out.println(it.getValue()+" "+it.getKey());
			}
			System.out.println("printing full map with set");
			Set st=mapp.entrySet();
			Iterator it=st.iterator();
			while(it.hasNext()) {
				System.out.println(it.next());
			}
			System.out.println("printing full map with extending Iterator");
			Iterator<Map.Entry<Integer, String>> itt= map.entrySet().iterator();
			while (itt.hasNext()) {
			    Map.Entry<Integer, String> entry = itt.next();
			    System.out.println(entry.getKey() + " => " + entry.getValue());
			}
			System.out.println("-------------HashMap-----------------------");
			HashMap<Integer,String> m=new HashMap<>();
			m.put(100, "Abhi");
			m.put(20, "sai");
			m.put(33, "Abhi");
			m.put(14, "sai");
			m.put(25, "Abhi");
			m.put(36, "sai");
			System.out.println("printing full map");
			System.out.println(m);
			System.out.println("printing full keys");
			for (Integer t:m.keySet()) {
				System.out.println(t);
			}
			System.out.println("printing full values");
			for(String t:m.values()) {
				System.out.println(t);
			}
			System.out.println("printing full values and keys");
			for(Map.Entry<Integer, String> t: m.entrySet()) {
				System.out.println(t.getValue()+" "+t.getKey());
			}
			System.out.println("printing full map using set");
			Set sttt=m.entrySet();
			Iterator itttt=sttt.iterator();
			while(itttt.hasNext()) {
				System.out.println(itttt.next());
			}
			System.out.println("printing full map using iterator");
			Iterator<Map.Entry<Integer, String>> ittt= m.entrySet().iterator();
			while (ittt.hasNext()) {
			    Map.Entry<Integer, String> entry = ittt.next();
			    System.out.println(entry.getKey() + " => " + entry.getValue());
			}
		}
}
