package Math;

import java.awt.GradientPaint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Gray_Code {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n =3;
		List<String> ans =Gray_Code(n);
		List< Integer> ll = new ArrayList<Integer>();
		for (int i = 0; i <ans.size(); i++) {
			ll.add(Integer.parseInt(ans.get(i),2));
		}
		System.out.println(ll);
		
	}

	public static List<String> Gray_Code(int n) {
		
		if (n==1) {
			return new ArrayList<String>(Arrays.asList("0","1"));
		}
		 List<String> ll= Gray_Code(n-1);
		 List<String> ans= new ArrayList<String>();
		 for (int i = 0; i < ll.size(); i++) {
			ans.add("0"+ll.get(i));
		}
		 
		 for (int i = ll.size()-1; i >=0; i--) {
			 ans.add("1"+ll.get(i));
		}
		
		 return ans;
	}
}
