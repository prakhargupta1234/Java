package Matrix;

public class RotateImage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		Rotate(arr);

	}

	public static void Rotate(int[][] arr) {
		int n = arr.length - 1;
		//transpose
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j <arr[0].length; j++) {
				int temp=arr[i][j];		
				arr[i][j]=  arr[j][i];
				arr[j][i]= temp;
				}

		}
		//reverse
		for (int i = 0; i < arr.length; i++) {
			int j =0;
			int k =arr.length-1;
			while (j<k) {
				int temp= arr[i][j];
				arr[i][j]= arr[i][k];
				arr[i][k]= temp;
				j++;
				k--;
			}
		}

		for (int i = 0; i < arr[0].length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();

		}
	}

}
