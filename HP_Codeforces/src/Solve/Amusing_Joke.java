package Solve;


import java.util.Arrays;
import java.util.Scanner;

public class Amusing_Joke {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String a= sc.next();
		String b= sc.next();
		String c= sc.next();
		String com= a+b;
		
		char [] arr1= com.toCharArray();
		char [] arr2= c.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if (Arrays.equals(arr1, arr2)) {
			System.out.println("YES");
		}else {
			System.out.println("NO");
		}
	}

}
