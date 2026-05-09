package Array;

public class Sort_Array_By_Parity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {0,1 };
		int []r = Sort_Array_By_Parity(arr);
		for (int i = 0; i < r.length; i++) {
			System.out.println(r[i]);
		}
	}

	public static int[] Sort_Array_By_Parity(int[] arr) {
		int i=0;
		int j=arr.length-1;
		while (i<j) {
			//System.out.println(i+" "+j);
			if (!iseven(arr[i])&& iseven(arr[j])) {
				int temp =arr[i];
				arr[i]= arr[j];
				arr[j]=temp;
				i++;
				j--;
			}else if (!iseven(arr[i])) {
				j--;
			}else if (iseven(arr[j])) {
				i++;
			}else {
				i++;
				j--;
			}
		}
		
		return arr;
		
	}
	public static boolean iseven(int n) {
		return n%2==0;
	}

}
