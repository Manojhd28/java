package Threads;

public class Properties {
public static void main(String[] args) {
	Thread th=new Thread();
	System.out.println(th.getId());
	System.out.println(th.getName());
	System.out.println(th.getPriority());
}
}
