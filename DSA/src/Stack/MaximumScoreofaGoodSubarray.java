package Stack;

import java.util.Stack;

public class MaximumScoreofaGoodSubarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {5,5,4,5,4,1,1,1};
		int k=0;
		System.out.println(CalculateArea(arr, k));
	}
	
	public static int CalculateArea(int[] arr,int k) {
		Stack<Integer> st= new Stack<Integer>();
		int area=0;
		for (int i = 0; i < arr.length; i++) {
			
			while (!st.isEmpty()&&arr[i]<arr[st.peek()]) {
				int h = arr[st.pop()];
				int r=i;
				if (r-1>=k) {
					if (st.isEmpty()) {
						area= Math.max(area, h*r);
					}else {
						int l = st.peek();
						if (l+1<=k) {
							area= Math.max(area, h*(r-l-1));
						}
						
					}
				}
				
			}
			st.push(i);
		}
		
		int r= arr.length;
		while (!st.isEmpty()) {
			int h = arr[st.pop()];
			//int r=i;
			if (r-1>=k) {
				if (st.isEmpty()) {
					area= Math.max(area, h*r);
				}else {
					int l = st.peek();
					if (l+1<=k) {
						area= Math.max(area, h*(r-l-1));
					}
					
				}
			}
			
		}
		return area;
	}

}
