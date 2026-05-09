package Array_Assignment1;

import java.util.Scanner;

public class Von_Neuma_Loves_Binary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			String n = sc.next();
			System.out.println(Binary(n));
		}
	}

	public static int Binary(String s) {
		int mul = 1;
		int sum = 0;
		for(int i =s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            if(ch=='1'){
                sum = sum +mul;

            }
            mul = mul*2;
        }
		return sum;
	}

}
