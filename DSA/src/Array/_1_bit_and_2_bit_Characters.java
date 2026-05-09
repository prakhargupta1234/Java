package Array;

public class _1_bit_and_2_bit_Characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,0,0};
		System.out.println(_1_bit_and_2_bit_Characters(arr));
	}

	public static boolean _1_bit_and_2_bit_Characters(int[] arr) {
		int i =0;
		
		for (i= 0; i < arr.length-1; ) {
			
			if (arr[i]==1) {
				i+=2;
			}else {
				i+=1;
			}
		}
		
		if (i==arr.length-1) {
			return true;
		}else {
			return false;
		}
	}
}
