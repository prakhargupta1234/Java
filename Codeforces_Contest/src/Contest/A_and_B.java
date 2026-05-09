package Contest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class A_and_B {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			String s= sc.next();
			
			int a= A_and_B(s,'a');
			int b= A_and_B(s,'b');
			System.out.println(Math.min(a, b));
		}
	}

	private static int A_and_B(String s, char c) {
		
		List<Integer> ll= new ArrayList<Integer>();
		
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i)==c) {
				ll.add(i);
			}
		}
		
		
		if (ll.size()<2) {
			return 0;
		}
		List<Integer> ans= new ArrayList<Integer>();
		
		for (int i = 0; i < ll.size(); i++) {
			ans.add(ll.get(i)-i);
		}
		
		Collections.sort(ans);
		
		int mididx= ans.size()/2;
		int mid= ans.get(mididx);
		int co=0;
		for (int i : ans) {
			co += Math.abs(i - mid);
		}
		
		return co;
	}

}
