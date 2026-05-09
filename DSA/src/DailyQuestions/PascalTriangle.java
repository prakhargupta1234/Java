package DailyQuestions;
import java.util.*;
public class PascalTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =1;
		List<List<Integer>> ans= new ArrayList<List<Integer>>();
	//	List<Integer> ll= new ArrayList<Integer>();
		Generate(n, ans);
		System.out.println(ans);
		
	}
	
	 public static void  Generate(int n,List<List<Integer>> ans) {
	        int star=1;
	        int i=0;
	       
	        while (i<n) {
	        	 int ncr=1;
				int j =0;
				List<Integer> ll= new ArrayList<Integer>();
				while (j<star) {
					ll.add(ncr);
					ncr= ((i-j)*ncr)/(1+j);
					j++;
				}
				ans.add(new ArrayList<Integer>(ll));
				star++;
				i++;
				
			}
	    }

}
