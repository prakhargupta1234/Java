package BitManipulation;

public class Minimum_Number_of_Operations_to_Make_Array_XOR_Equal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,1,3,4};
		int k=1;
		System.out.println(Minimum_Number_of_Operations(arr, k));
	}
	
public static int Minimum_Number_of_Operations(int[] arr, int k) {
        int ans=0;
        for (int i = 0; i < arr.length; i++) {
			ans= ans^arr[i];
		}
        return ans;
    }

}
