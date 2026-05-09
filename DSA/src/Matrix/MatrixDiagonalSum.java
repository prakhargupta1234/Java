package Matrix;

public class MatrixDiagonalSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr= {{1,2,3},{4,5,6},{7,8,9}};
		System.out.println(DiagonalSum(arr));
	}
	
	 public static int DiagonalSum(int[][] arr) {
	        int primary=0;
	        int secondary=0;
//	        for (int i = 0; i < arr.length; i++) {
//				
//				for (int j = arr.length-1; j>=0; j--) {
//					if (i==j) {
//						primary= primary+ arr[i][j];
//					//	System.out.println(arr[i][j]);
//					}
//					if (i!=j&&i+j==arr.length-1) {
//						secondary = secondary+arr[i][j];
//				//		System.out.println(arr[i][j]);
//					}
//				}
//			}
	        int n = arr.length-1;
	        for (int i = 0; i < arr.length; i++) {
				primary= primary+ arr[i][i];
				if (n-i!= i) {
					secondary= secondary+arr[i][n-i];
				}
				
			}
	        
	      

	        return primary+ secondary;
	    }

}
