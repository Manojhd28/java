package arraylist;

import java.util.ArrayList;

public class Sample3 {
	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(25);
		a.add("hello");
		a.add(true);
		a.add('s');
		ArrayList a1=new ArrayList();
		a1.add(25.25);
		a1.add(25);
		a1.add(26);
		a1.add(null);
		a1.add(45);
		System.out.println(a);
		System.out.println(a1);
		System.out.println("----------");
		a.addAll(a1);
		System.out.println(a);
		System.out.println(a1);
	}
}
