package arraylist;

import java.util.ArrayList;

public class Sample1 {
public static void main(String[] args) {
	ArrayList a=new ArrayList();
	a.add(25);
	a.add("hello");
	a.add(true);
	a.add('s');
	a.add(25.25);
	a.add(25);
	a.add(26);
	a.add(null);
	a.add(45);
	System.out.println(a);
	System.out.println(a.size());
	System.out.println(a.isEmpty());
	a.clear();
	System.out.println(a);
}
}
