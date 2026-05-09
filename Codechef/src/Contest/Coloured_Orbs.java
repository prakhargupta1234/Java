package Contest;

import java.util.Scanner;

public class Coloured_Orbs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		int r=sc.nextInt();
		int b= sc.nextInt();
		System.out.println(Coloured_Orbs(r,b));
		
	}

	private static int Coloured_Orbs(int r, int b) {
		int x= Math.min(r, b);
		int y= Math.max(r, b);
		
		int ans =0;
		ans= x*5;
		if (x==r) {
			ans= ans+((y-x)*2);
		}else{
			ans= ans+((y-x)*1);
		}
		
		return ans;
	}

}
