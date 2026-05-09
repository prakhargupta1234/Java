package Solve;

import java.util.Scanner;

public class Boring_Apartments {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for(int i=0;i<t;i++) {
			int n = sc.nextInt();
			int val= n%10;
			int l= String.valueOf(n).length();
			int ans= (val-1)*10;
			if(l==1) {
				ans+=1;
			}else if(l==2) {
				ans+=3;
			}else if(l==3) {
				ans+=6;
			}else {
				ans+=10;
			}
			System.out.println(ans);
		}

	}

}
