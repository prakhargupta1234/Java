package Time_Interval;

import java.util.Arrays;

public class Non_overlapping_Intervals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { {1,2}, {2,3}, {3,4},{1,3} };
		System.out.println(Non_overlappin_Intervals(arr));
	}

	public static int Non_overlappin_Intervals(int[][] arr) {
		Arrays.sort(arr,(a,b)->(a[1]-b[1]));
		int activity=1;
		int end= arr[0][1];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i][0]>=end) {
				activity++;
				end=arr[i][1];
			}
		}
		
		return Math.abs(activity-arr.length);
	}
}
