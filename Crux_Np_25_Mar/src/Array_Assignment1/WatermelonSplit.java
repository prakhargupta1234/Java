package Array_Assignment1;

import java.util.Scanner;

public class WatermelonSplit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i= sc.nextInt();
		
		
		if (i%2!=0) {
			System.out.println("NO");
	
		}else {
			
			if (check(i)) {
				System.out.println("YES");
			}else {
			System.out.println("NO");
			}
		}
		
		
		
	}
	public static boolean check(int i) {
		for (int j = i/2; j < i; j++) {
			for (int j2 = 1; j2 <i; j2++) {
				if (j+j2==i) {
					if (j%2==0 && j2%2==0) {
						return true;
					}
				}
			}
		}
		return false;
	}

}
