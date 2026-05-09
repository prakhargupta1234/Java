package Lec4;
import java.util.*;
public class forloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		int count =0;
		int i =2;
		while(i<n) {
			if(n%i==0) {
				count++;
				break;
			}
			i++;
		}
		if(count<1) {
			System.out.println("Prime");
		}
		else {
			System.out.println("Not Prime");
		}

	}

}
