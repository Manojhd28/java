package Threads;
class demo extends Thread{
	public void run() {
		for (int i = 1; i < 11; i++) {
			System.out.println(i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				System.out.println("ha");
			}
		}
	}
}
class demo1 implements Runnable{
	public void run() {
		for (int i = 11; i < 21; i++) {
			System.out.println(i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				System.out.println("ha");
			}
		}
	}
}
public class Example {
public static void main(String[] args) {
	demo d=new demo();
	d.start();
	demo1 d1=new demo1();
	Thread th=new Thread(d1);
	th.start();
}
}
