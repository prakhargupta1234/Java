package Array;

public class Third_Maximum_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,-2147483648};
		System.out.println(Third_Maximum_Number(arr));
	}

	public static int Third_Maximum_Number(int[] arr) {
		long max= Long.MIN_VALUE;
		long smax=Long.MIN_VALUE;
		long thmax=Long.MIN_VALUE;
		if (arr.length<2) {
			return arr[0];
		}
		if (arr.length<3) {
			return Math.max(arr[0], arr[1]);
		}
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]>max) {
				smax= max;
				max= arr[i];
			}else if (arr[i]<max&& arr[i]>smax) {
				smax= arr[i];
			}
		}
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]!= max&& arr[i]!= smax&& arr[i]>thmax) {
				thmax= arr[i];
			}
		}
		
		if (thmax!=Long.MIN_VALUE) {
			return (int)thmax;
		}
		return (int)max;
	}
}
