package Lec9;

public class majority_elements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 3,3,4 };
		System.out.println(majority(arr));
	}

	public static int majority(int[] arr) {
		int e = arr[0];
		int vote = 1;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] == e) {
				vote++;
			} else {
				vote--;
				if (vote == 0) {
					e = arr[i];
					vote = 1;
				}
			}
		}
		return e;
	}
}



