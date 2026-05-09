package StringAssignment;

import java.util.Scanner;

public class Playing_with_Good_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		System.out.println(Playing_with_Good(s));
	}
    public static int Playing_with_Good(String s) {
    	int max=0;
    	int curr=0;
    	for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (isGood(ch)) {
				curr++;
			}else {
				max= Math.max(max, curr);
				curr=0;
			}
		}
    	max= Math.max(max, curr);
    	return max;
    }
    
    public static boolean isGood(char ch) {
    	if (ch=='a'||ch=='e'|| ch=='i'|| ch=='o'|| ch=='u') {
			return true;
		}
    	return false;
    }

}
