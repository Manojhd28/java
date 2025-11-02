package ComparatorComparable;

import java.util.Arrays;
import java.util.Comparator;

final class example {
	int id ;
	String name;
	double age;
	public example(int id, String name, double age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString() {
		return "[id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	
}
public class ExampleComparator implements Comparator<example> {

	
	public int compare(example o1, example o2) {
		return o1.id-o2.id;
	}
	public static void main(String[] args) {
		example e1=new example(5,"demo",25);
		example e2=new example(4,"memo",20);
		example e3=new example(3,"cemo",19);
		example e4=new example(2,"aemo",13);
		example e5=new example(1,"temo",11);
		example[] e= {e1,e2,e3,e4,e5};
		Arrays.sort(e,new ExampleComparator());
		for (int i = 0; i < e.length; i++) {
			System.out.println(e[i]);
		}
	}

}
