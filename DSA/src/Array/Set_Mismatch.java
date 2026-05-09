package Array;

import java.util.Set;

public class Set_Mismatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,2,4};
		int[] r= set
		System.out.println(Set_Mismatch(arr));
	}

	public static int[] Set_Mismatch(int[] arr) {
			int x= Find_the_Duplicate_Number(arr);
			int y=0;
			boolean [] seen = new boolean[arr.length+1];
			
			for (int i = 0; i < arr.length; i++) {
				int idx= arr[i];
				seen[idx]=true;
			}
			for (int i = 1; i <= arr.length; i++) {
				if (!seen[i]) {
					y=i;
					break;
				}
			}
			return new int[] {Math.min(x, y), Math.max(x, y)};
	}
	
	  public static int Find_the_Duplicate_Number(int[] arr) {
          boolean[] visisted= new boolean[arr.length+1];
          
          for (int i = 0; i < arr.length; i++) {
        	  int idx= arr[i];
			if (visisted[idx]==true) {
				return idx;
			}
			visisted[idx]= true;
		}
          return -1;
	  }

}
