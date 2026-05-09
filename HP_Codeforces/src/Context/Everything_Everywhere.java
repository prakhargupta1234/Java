package Context;

import java.util.Scanner;

public class Everything_Everywhere {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
       
        int t = sc.nextInt();
        for (int k =0;k<t;k++) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            System.out.println(Everything_Everywhere(n , arr));
        }
        
    }

	private static int Everything_Everywhere(int n, int[] arr) {
		int c = 0;
	    
	    for (int i = 0; i < n - 1; i++) {
	        int a = arr[i];
	        int b = arr[i + 1];
	        int d = Math.abs(a - b);
	        if (d == gcd(a, b)) {
	            c++;
	        }
	    }
	   
	    return c;
	}

	
   
    public static int gcd(int a, int b) {
        while (a>0&&b>0) {
           if(a>b) {
        	   	a=a%b;
           }else {
        	   	b= b%a;
           }
        }
        if(a==0) {
        	return b;
        }else {
        	return a;
        }
    }
}