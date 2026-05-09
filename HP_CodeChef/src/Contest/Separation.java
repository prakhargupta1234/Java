package Contest;

import java.util.Scanner;

public class Separation {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for(int i=0;i<t;i++){
		    int n = sc.nextInt();
		    int x= sc.nextInt();
		    int [] arr= new int[n];
		    for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
		    
		    if (Separation(arr, x)) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
		    
	}
	}

	private static boolean Separation(int[] arr, int x) {
		int n = arr.length;
		int s=0;
		int e=0;
		int l=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]<x) {
				s++;
			} else if (arr[i]==x) {
				e++;
			}else if (arr[i]>x) {
				l++;
			}
		}	
		
		if(s>0&&l>0&&e==0) {
			return false;
		}
		return true;
	}

}
