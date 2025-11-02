package ComparatorComparable;

import java.util.Arrays;

 class Demo1 implements Comparable<Demo1>{
	String name;
	int id;
	public Demo1(String name, int id) {
		this.name = name;
		this.id = id;
	}
	
	public String toString() {
		return name+"  "+id;
	}
	public int compareTo(Demo1 a) {
		
		return this.id-a.id;
//		return this.name.compareTo(a.name);
	}
}
public class Excomparable {
public static void main(String[] args) {
	Demo1 d1=new Demo1("abc", 444);
	Demo1 d2=new Demo1("cba", 222);
	Demo1 d3=new Demo1("bca", 333);
	Demo1 d4=new Demo1("def", 147);
	Demo1[] dd= {d1,d2,d3,d4};
	Arrays.sort(dd);
	for (int i = 0; i < dd.length; i++) {
		System.out.println(dd[i]);
	}

}

}
