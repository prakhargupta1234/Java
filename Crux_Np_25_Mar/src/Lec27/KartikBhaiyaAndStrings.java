package Lec27;

import java.util.Scanner;

public class KartikBhaiyaAndStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int flip = sc.nextInt();
		String s = sc.next();
		int x1= KartikBhaiyaAndString(s, flip, 'a');
		int x2= KartikBhaiyaAndString(s, flip, 'b');
		System.out.println(Math.max(x1, x2));
		

	}

	public static int KartikBhaiyaAndString(String s, int flip, char ch) {
		
		int si=0;
		int ei=0;
		int ans=0;
		int f=0;
		while (ei<s.length()) {
			
			//growing 
			if (s.charAt(ei)==ch) {
				f++;
			}
			
			
			//shrink
			while (f>flip&&si<=ei) {
				if (s.charAt(si)==ch) {
					f--;
				}
				si++;
			}
			
			//answer calculate
			ans = Math.max(ans, ei-si+1) ;
			ei++;
		}
		return ans;
		
	}
}
