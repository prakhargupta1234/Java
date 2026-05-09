package Array;

public class Partition_Array_According_to_Given_Pivot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 9,12,5,10,14,3,10 };
		int pivot= 10;
		int []r = Partition_Array_According_to_Given_Pivot(arr, pivot);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i]+" ");
		}

	}

	public static int[] Partition_Array_According_to_Given_Pivot(int[] arr, int pivot) {

		int [] ans= new int[arr.length];
		int less=0;
		int equal= 0;
		int greater=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]<pivot) {
				less++;
			}else if (arr[i]==pivot) {
				equal++;
			}else if (arr[i]>pivot) {
				greater++;
			}
		}
		int l=0;
		int eq=less;
		int gt= less+equal;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]<pivot) {
				ans[l]= arr[i];
				l++;
			}else if (arr[i]==pivot) {
				ans[eq]= arr[i];
				eq++;
			}else if (arr[i]>pivot) {
				ans[gt]= arr[i];
				gt++;
			}
		}
		
		return ans;
	}

	
}
