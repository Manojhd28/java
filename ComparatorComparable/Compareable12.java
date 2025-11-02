package ComparatorComparable;
import java.util.Arrays;
class Employee implements Comparable<Employee>
{
	int id;
	String name;
	double sal;
	char grade;
	String comname;

public Employee(int id,String name,double sal,char grade,String comname) {
	this.id=id;
	this.name=name;
	this.sal=sal;
	this.grade=grade;
	this.comname=comname;
}
public String toString() {
	return id+""+name+""+sal+""+grade+""+comname;	
}
public int compareTo(Employee e) {
	//return this.id-e.id;
	//return this.name.compareTo(e.name);
	//return (int)(this.sal-e.sal);
	//return this.grade-e.grade;
	return this.comname.compareTo(e.comname);	
}
}

public class Compareable12 {
public static void main(String[] args) {
	Employee e1=new Employee(1," Rahul ",2500.9,'A'," Jspiders ");
	Employee e2=new Employee(2," Sudeep ",2560.9,'A'," Qspiders ");
	Employee e3=new Employee(3," Darshan ",2599.9,'A'," Prospiders ");
	Employee e4=new Employee(4," Prajwal ",2799.9,'A'," Jspiders");
	Employee e5=new Employee(5," Vinuth ",2399.9,'A'," Pyspiders");
	Employee[] ee= {e1,e2,e3,e4,e5};
	Arrays.sort(ee);
	for(int i=0;i<ee.length;i++) {
		System.out.println(ee[i]);
	}
	
}
	
}
