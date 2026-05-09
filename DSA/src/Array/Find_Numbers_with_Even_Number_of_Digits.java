package Array;

public class Find_Numbers_with_Even_Number_of_Digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 12, 345, 2, 6, 7896 };
		System.out.println(Find_Numbers(arr));
	}

	public static int Find_Numbers(int[] arr) {
		int c=0;
		for (int i = 0; i < arr.length; i++) {
			String s= String.valueOf(arr[i]);
			if (s.length()%2==0) {
				c++;
			}
		}
		
		return c;
	}
}
