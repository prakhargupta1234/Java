package Math;

import java.util.*;

public class Reverse_Integer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 321;
		System.out.println(Reverse(x));
	}

	public static int Reverse(int x) {

		boolean negative = false;
		if (x < 0) {
			negative = true;
			x =-x;
		}
	
		long ans=0;
		while (x>0) {
			int rem = x%10;
			ans = ans*10+ rem;
			x=x/10;
		}
		//System.out.println(ans);
		
		if (negative) {
			ans= -ans;
		}
		
		if (ans>Integer.MAX_VALUE|| ans<Integer.MIN_VALUE) {
			return 0;
		}
		
		return (int)ans;
		
	}

}
