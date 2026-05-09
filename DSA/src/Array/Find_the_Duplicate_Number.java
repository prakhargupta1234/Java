package Array;

public class Find_the_Duplicate_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,3,3,3,3};
		System.out.println(Find_the_Duplicate_Number(arr));
	}

	  public static int Find_the_Duplicate_Number(int[] arr) {
          boolean[] visisted= new boolean[arr.length];
          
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
