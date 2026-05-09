package Array_Assignment1;

import java.util.Scanner;

public class MajorityElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		System.out.println(Majority(arr));
	}
	public static int Majority(int[] arr) {
		int ele= arr[0];
		int vote =1;
		for (int i = 1; i < arr.length; i++) {
			if (ele== arr[i]) {
				vote++;
			}else {
				vote--;
				if (vote==0) {
					ele= arr[i];
					vote =1;
				}
			}
		}
		return ele;
	}

}
