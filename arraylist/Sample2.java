package arraylist;

import java.util.ArrayList;

public class Sample2 {
	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(25);
		a.add("hello");
		a.add(true);
		a.add('s');
		a.add(25.25);
		
		System.out.println(a);
		System.out.println(a.contains(48));
//		System.out.println(a.isEmpty());
		a.remove("hello");
		System.out.println(a);
	}
}
