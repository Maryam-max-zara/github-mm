package org.list;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.TreeSet;
public class Sample {
	public static void main(String[] args) {
		List<Integer> l=new ArrayList<Integer>();
		l.add(10);
		l.add(10); 
		l.add(80);
		l.add(80);
		l.add(100);
		System.out.println(l);
		for(int i=0;i<l.size();i++) {
			System.out.println(l.get(i));
		}
			
		Set<Integer> s=new TreeSet<Integer>();
		s.addAll(l);
		System.out.println(s);
		for(Integer k:s) {
			System.out.println(k);
		}
	}

}
