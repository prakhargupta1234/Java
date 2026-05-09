package Matrix;

public class Check_if_Every_Row_and_Column_Contains_All_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 1, 2, 3 }, { 3, 1, 2 }, { 2, 3, 1 } };
		System.out.println(CheckValid(arr));
	}

	public static boolean CheckValid(int[][] arr) {
		int n = arr.length;
		
		for (int r = 0; r < arr.length; r++) {
			boolean [] rval= new boolean [n+1];
			boolean [] cval= new boolean [n+1];
			
			for (int c = 0; c < arr.length; c++) {
				int row= arr[r][c];
				int col= arr[c][r];
				if (rval[row]==true|| cval[col]==true) {
					return false;
				}
				rval[row]= true;
				cval[col]= true;
			}
		}
		
		return true;
	}
}
