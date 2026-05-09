package String;

public class Check_if_All_As_Appears_Before_All_Bs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println(Check_if_All_As_Appears("bbb"));
	}

	public static boolean Check_if_All_As_Appears(String s) {
		for (int i = 0; i < s.length()-1; i++) {
			char ch = s.charAt(i);
			if (ch=='b') {
				char ch2= s.charAt(i+1);
				if (ch!= ch2) {
					return false;
				}
			}
					
		}
		
		return true;
	}
}
