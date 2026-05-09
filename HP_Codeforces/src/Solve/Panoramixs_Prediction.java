package Solve;

import java.util.Scanner;

public class Panoramixs_Prediction {

	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int m = sc.nextInt();

	        int i = n + 1;
	       
	        while (true) {
	            if (isPrime(i)) {
	                if (i == m) {
	                    System.out.println("YES");
	                } else {
	                    System.out.println("NO");
	                }
	                break;
	            }
	            i++;
	        }

	        sc.close();
	    }

	    public static boolean isPrime(int x) {
	        if (x < 2) return false;

	        for (int i = 2; i * i <= x; i++) {
	            if (x % i == 0) {
	                return false;
	            }
	        }
	        return true;
	    }

	}