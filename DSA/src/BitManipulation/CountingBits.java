package BitManipulation;

import java.util.ArrayList;
import java.util.List;

public class CountingBits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		int n =5;
		int[] r= CountingBits(n);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i]+" ");
		}

	}

	public static int[] CountingBits(int n) {
		int[] arr= new int[n+1];
		List<Integer> ll = new ArrayList<Integer>();
		for (int i = 0; i <arr.length; i++) {
			  int c=0;
			  int x=i;
		        while(x>0){
		            c++;
		            x = x&(x-1);
		        }
		        ll.add(c);
			
		}
		
		for (int i = 0; i < ll.size(); i++) {
			arr[i]= ll.get(i);
		}
		return arr;
	}
}
