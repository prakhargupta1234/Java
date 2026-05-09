package Lec9;

public class insertion_sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {4,1 , 3,4,5,9,6};
		//insert_last_element(arr, arr.length-1);
		sort(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void sort(int[] arr) {
		for (int i = 1; i < arr.length; i++) {
			insert_last_element(arr, i);
		}
	}
	public static void insert_last_element(int[] arr, int i)  // i ==last element
	{
		int j = i-1;
		int item = arr[i];
		while (j>=0 && arr[j]> item) {
			arr[j+1]=arr[j];
			arr[j]= item;
			j--;
		}
		
		// retrun index j+1 if need
	}
}
