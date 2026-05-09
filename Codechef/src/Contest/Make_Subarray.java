package Contest;

import java.util.Scanner;

public class Make_Subarray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t= sc.nextInt();
		for(int i =0; i<t; i++){
		    int n = sc.nextInt();
		    String s= sc.next();
		    System.out.println(Make_Subarray(n,s));
		}

	}
	private static int Make_Subarray(int n, String s) {
		int ans=0;
		int f1= first_one(n,s);
		int l1= last_one(n,s);
		if (f1==-1||l1==-1) {
			return 0;
		}
		
		for (int i = f1; i <=l1; i++) {
			if (s.charAt(i)=='0') {
				ans++;
			}
		}
		return ans;
	}
	
	private static int last_one(int n, String s) {
		for (int i = n-1; i>=0; i--) {
			if (s.charAt(i)=='1') {
				return i;
			}
		}
		return -1;
	}
	private static int first_one(int n, String s) {
		for (int i = 0; i < n; i++) {
			char ch= s.charAt(i);
			if (ch=='1') {
				return i;
			}
		}
		return -1;
	}

	
    
}
