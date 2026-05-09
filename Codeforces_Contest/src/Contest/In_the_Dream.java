package Contest;

import java.util.Scanner;

public class In_the_Dream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int fr= sc.nextInt();
			int fk= sc.nextInt();
			int sr= sc.nextInt();
			int sk= sc.nextInt();
			
			if (In_the_Dream(fr,fk)&& In_the_Dream(sr-fr,sk-fk)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
			
		}
	}

	private static boolean In_the_Dream(int fr, int fk) {
		int m= Math.max(fr, fk);
		int n = Math.min(fk, fr);
		if (m<=2*(n+1)) {
			return true;
		}else {
			return false;
		}
	}

}
