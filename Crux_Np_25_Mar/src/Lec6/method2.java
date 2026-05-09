package Lec6;

public class method2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hey");
		int a =addition();
		System.out.println(a);
		System.out.println(addition());
		System.out.println("bye");

	}
	
	public static int  addition() {
		int a =5;
		int b =6;
		int c = a+b;
		sub();
		//System.out.println(c);
		return c;
		
	}
	public static void sub() {
		int a =5;
		int b =6;
		int c = a-b;
		System.out.println(c);
		
	}

	}


