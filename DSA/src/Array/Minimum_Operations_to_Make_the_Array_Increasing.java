package Array;

public class Minimum_Operations_to_Make_the_Array_Increasing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,1};
		System.out.println(Minimum_Operations_to_Make_the_Array_Increasing(arr));
	}

	public static int Minimum_Operations_to_Make_the_Array_Increasing(int[] arr) {
		int c=0;
		int min= arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i]<=min) {
				int x= min- arr[i]+1;
				arr[i]= arr[i]+x;
				min= arr[i];
				c=c+x;
			}else {
				min= arr[i];
			}
		}
		
		return c;
		
	}
}
