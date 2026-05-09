package Sorting;

public class QuickSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {4,6,2,5,7,9,1,3};
		QuickSort(arr, 0, arr.length-1);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}
	
	public static void QuickSort(int[] arr, int low, int high) {
		if (low>=high) {
			return;
		}
		
		int idx= Partition(arr, low, high);
		QuickSort(arr, low, idx-1);
		QuickSort(arr, idx+1, high);
	}

	private static int Partition(int[] arr, int low, int high) {
	    int pivot = arr[high]; // choose last element as pivot
	    int i = low - 1;       // index of smaller element

	    for (int j = low; j < high; j++) {
	        if (arr[j] <= pivot) {
	            i++;
	            // swap arr[i] and arr[j]
	            int temp = arr[i];
	            arr[i] = arr[j];
	            arr[j] = temp;
	        }
	    }

	    // place pivot in correct position
	    int temp = arr[i + 1];
	    arr[i + 1] = arr[high];
	    arr[high] = temp;

	    return i + 1;
	}

}
