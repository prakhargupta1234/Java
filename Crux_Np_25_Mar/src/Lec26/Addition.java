package Lec26;

import java.util.Iterator;

public class Addition {

	public static void main(String[] args) {
		System.out.println(add(5, 7));
		System.out.println(add(5, 7,9));
		System.out.println(add(5, 7,9l));
		System.out.println(add(5, 7.5f,4l));

	}

	public static int add(int a, int b) {
		return a+b;
	}
	

	public static int add(int a, int b, int c) {
		return a+b+c;
	}
	
	public static int add(int a, int b, long c) {
		return (int)(a+b+c);
	}
	
	public static int add(int a, float b, long c) {
		return (int)(a+b+c);
	}
	
	public static int add(int  ...a) {  //pass multiple argument 
		int sum =0;
		for (int i = 0; i < a.length; i++) {
			sum = sum +a[i];
		}
		return sum;
	}
	
	
	public static int add(int x,int  ...a) {  //pass multiple argument 
		int sum =0;
		for (int i = 0; i < a.length; i++) {
			sum = sum +a[i];
		}
		return sum;
	}
	
//	public static int add(int  ...a,int x) {  //pass multiple argument 
//		int sum =0;                                 this can not be done 
//		for (int i = 0; i < a.length; i++) {
//			sum = sum +a[i];
//		}
//		return sum;
//	}
	
}
