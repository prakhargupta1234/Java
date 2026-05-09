package Lec22;

import java.util.Random;

public class RandomNumber {

	public static void main(String[] args) {
	
		int low=10;
		int high=100;
		Random rm= new Random();
		for (int i = 0; i < 10; i++) {
			int x= rm.nextInt(high-low)+low;
			System.out.println(x);
		}
	}

}
