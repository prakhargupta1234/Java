package Recursion_Assignment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Dictionary_Order_Larger {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		List<String> ll = new ArrayList<String>();
		print(s, "", ll);
		
		List<String> ans = new ArrayList<String>();
		for (int i = 0; i < ll.size(); i++) {
			if (ll.get(i).compareTo(s)>0) {
				ans.add(ll.get(i));
			}
		}
		if (ans.size()==0) {
			System.out.println(s);
		}else {
			String a= ans.get(0);
			System.out.println(a);
		}
	}
	public static void print(String ques, String ans,List<String> ll) {
		if (ques.length()==0) {
			//System.out.println(ans);
			ll.add(ans);
			return;
		}
		for (int i = 0; i <ques.length(); i++) {
			char ch = ques.charAt(i);
			if (Is_Preasent(ques, ch, i) == false) {
				String s1= ques.substring(0,i);
				String s2= ques.substring(i+1);
				print(s1+s2, ans+ch,ll);
			}
			
		}
	}
	
	public static boolean Is_Preasent(String str, char ch, int i) {
		for (int j = i+1; j < str.length(); j++) {
			if (str.charAt(j)==ch) {
				return true;
			}
			
		}
		return false;
	}
}
