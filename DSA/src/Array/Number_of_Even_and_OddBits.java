package Array;

import java.util.*;



public class Number_of_Even_and_OddBits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =50;
		int[] r= EvenOddBit(n);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i]+" ");
		}
	}

	public static  int[] EvenOddBit(int n) {
//		long binary=0;
//		int mul=1;
//		while(n>0) {
//			int rem= n%2;
//			binary= binary+rem*mul;
//			mul= mul *10;
//			n= n/2;
//			
//		}
//		System.out.println(binary);
//		String s= String.valueOf(binary);
//		int even=0;
//		int odd=0;
//		int pos=0;
//		for (int i = s.length()-1; i >= 0; i--) {
//			if (s.charAt(i)!='0') {
//				if (pos%2==0) {
//					even++;
//				}else {
//					odd++;
//				}
//			}
//			pos++;
//		}
//		
//		return new int[] {even, odd};
		
		
		int even =0;
		 int odd=0;
		 int pos=0;
		 while (n>0) {
			 if ((n&1)==1) {
				if (pos%2==0) {
					even++;
				}else {
					odd++;
				}
			}
			 n>>=1;
			pos++;
		}
		 
		 return new int[] {even , odd};
	}

}
