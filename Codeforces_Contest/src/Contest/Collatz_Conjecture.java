package Contest;

import java.util.Scanner;

import javax.swing.text.rtf.RTFEditorKit;

public class Collatz_Conjecture {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int k= sc.nextInt();
			int x= sc.nextInt();
			
			System.out.println(Collatz_Conjecture(k,x));
		}
	}

	private static int Collatz_Conjecture(int k, int x) {
		int ans=-1;
		
		for (int i =1; i <= 1000; i++) {
			int start= i;
			for (int j = 0; j < k; j++) {
				if (start%2==0) {
					start= start/2;
				}else {
					start=start*3+1;
				}
			}
			if ( start==x) {
				return i;
			}
		}
		
		return -1;
	}

}
