package Contest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Small_GCD_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			Small_GCD_Sort(n);
		}
	}

	private static void Small_GCD_Sort(int n) {
		List<int[]> ll = new ArrayList<int[]>();
		for (int i = 1; i <=n; i++) {
			ll.add(new int[] {i, gcd(i, n)});
		}
		
		Collections.sort(ll, (a,b)->{
			if (a[1]!= b[1]) {
				return b[1]-a[1];
			}
			return a[0]-b[0];
		});
		
		for (int i = 0; i <ll.size(); i++) {
			System.out.print(ll.get(i)[0]+" ");
		}
		System.out.println();
	}
	
	private static int gcd(int a, int b) {
		if (b==0) {
			return a;
		}
		return gcd(b, a%b);
	}

}
