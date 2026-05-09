package Matrix;

public class Richest_Customer_Wealth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr= {{1,5,1},{7,3,1},{5,3,8}};
		System.out.println(Richest_Customer_Wealth(arr));
	}

	public static int Richest_Customer_Wealth(int[][] arr) {
		int max= Integer.MIN_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			int sum=0;
			for (int j = 0; j < arr[0].length; j++) {
				sum = sum + arr[i][j];
			}
			max= Math.max(max, sum);
		}
		
		return max;
	}
}
