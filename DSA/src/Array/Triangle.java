package Array;

import java.util.Iterator;
import java.util.List;

public class Triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int Triangle(List<List<Integer>> triangle) {

		int ans = 0;
		for (int i = 0; i < triangle.size(); i++) {
			List<Integer> row = triangle.get(i);
			int min= minimum(row);
			ans= ans+ min;
			
		}
		
		return ans;
		
		

		
	}
	
	public static int minimum(List<Integer> row) {
		int min= row.get(0);
		for (int i = 1; i <row.size(); i++) {
			if (row.get(i)<min) {
				min= row.get(i);
			}
		}
		return min;
	}

}
