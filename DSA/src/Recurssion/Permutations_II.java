package Recurssion;

import java.util.ArrayList;
import java.util.List;

public class Permutations_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,2};
		System.out.println(permuteUnique(arr));
	}

	 public static List<List<Integer>> permuteUnique(int[] nums) {
	        String ques= "";
	        for (int i = 0; i < nums.length; i++) {
				ques=ques+nums[i];
			}
	        Print(ques,"");
	        System.out.println(answ);
	        return answ;
	    }
	static  List<Integer> ll = new ArrayList<Integer>();
	static  List<List<Integer>> answ= new ArrayList<List<Integer>>();
	 public static void Print(String ques, String ans) {
		 
		 if (ques.length()==0) {
			answ.add(new ArrayList<Integer>(Integer.parseInt(ans)));
			return;
		}
		for (int i = 0; i < ques.length(); i++) {
			char ch = ques.charAt(i);
			if (ispresent(ques, ch, i+1)==false) {
				String s1= ques.substring(0,i);
				String s2= ques.substring(i+1);
				Print(s1+s2, ans+ch);
			}
		}
		 
	 }

	private static boolean ispresent(String ques, char ch, int i) {
		
		for (int j = i; j <ques.length(); j++) {
			if (ques.charAt(j)==ch) {
				return true;
			}
		}
		return false;
	}
}
