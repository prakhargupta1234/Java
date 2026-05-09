package Contest;

import java.util.Scanner;

public class Make_An_AP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int [] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			System.out.println(Make_An_AP(n ,arr));
		}
	}

	public static int gcd(int a, int b) {
		while (a>0&&b>0) {
			if(a>b) {
				a= a%b;
			}else {
				b= b%a;
			}
	        
		}
		
		if (a==0) {
			return b;
		}
		return a;
    }
	private static int  Make_An_AP(int n, int[] arr) {
		int diff= arr[1]- arr[0];
        for(int i = 1; i < n - 1; i++){
            int gcd = arr[i+1] - arr[i];
            diff = gcd(gcd, diff);
        }
  
        int ele = ((arr[n-1] - arr[0]) / diff) + 1;
        int op = ele - n;

        return op;
	}

}
