package Objectclass;

import java.util.Objects;

class demo{
	String s;
	int id;
	public demo(String s, int id) {
		this.s = s;
		this.id = id;
	}
	@Override
	public String toString() {
		return  s+"  "+id;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, s);
	}
	@Override
	public boolean equals(Object obj) {
		demo d1=(demo)obj;
		return this.id==d1.id && Objects.equals(s,d1.s);
 	}
	
}
public class Overrideequals {
public static void main(String[] args) {
	demo d=new demo("ram", 12);
	demo d2=new demo("rama", 12);
	System.out.println(d+"\n"+d2);
	System.out.println(d.equals(d2));
	System.out.println(d.hashCode());
	System.out.println(d2.hashCode());
	
}

}
