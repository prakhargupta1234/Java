package Array;

public class Check_array_is_sorted_or_not {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,3,4,1};
		System.out.println(Check_array_is_sorted_or_not(arr));
	}
	
	public static boolean Check_array_is_sorted_or_not(int[] arr) {
		for (int i = 1; i < arr.length; i++) {
			if (!(arr[i]>=arr[i-1])) {
				return false;
			}
		}
		return true;
		
	}

}
