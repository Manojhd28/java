package ComparatorComparable;

import java.util.Arrays;
import java.util.Comparator;

final class Tracker{
	int age;
	String name;
	double salary;
	public Tracker(int age, String name, double salary) {
		super();
		this.age = age;
		this.name = name;
		this.salary = salary;
	}
	
	public String toString() {
		
		return age+" "+name+" "+salary;
	}
}
public class Comparator1 implements Comparator<Tracker> {
public static void main(String[] args) {
	Tracker t1=new Tracker(23,"darshan",15000.5);
	Tracker t2=new Tracker(20,"prajwal",25000.7);
	Tracker t3=new Tracker(21,"vinuth",35000.98);
	Tracker[] arr= {t1,t2,t3};
	Arrays.sort(arr,new Comparator1() );
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
	
}
	
	public int compare(Tracker o1, Tracker o2) {
		return o1.age-o2.age;
//		return (int)(o1.salary=o2.salary);
//		return o1.name.compareTo(o2.name);

	}

}
