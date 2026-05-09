package Array;

public class Delete_Columns_to_Make_Sorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr = { "cba", "daf", "ghi" };
		System.out.println(Delete_Columns_to_Make_Sorted(arr));
	}

	public static int Delete_Columns_to_Make_Sorted(String[] strs) {
		int c = 0;
		for (int i = 0; i < strs[0].length(); i++) {
			if (!issorted(strs, i)) {
				c++;
			}
		}
		return c;

	}

	public static boolean issorted(String[] arr, int i) {
		for (int j = 0; j < arr.length - 1; j++) {
			char ch1= arr[j].charAt(i);
			char ch2= arr[j+1].charAt(i);
			if ((ch1 - 'a') > (ch2-'a')) {
				return false;
			}
		}
		return true;
	}
}
