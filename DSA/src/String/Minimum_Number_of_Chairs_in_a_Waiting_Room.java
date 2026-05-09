package String;

public class Minimum_Number_of_Chairs_in_a_Waiting_Room {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "ELEELEELLL";
		System.out.println(Minimum_Number_of_Chairs_in_a_Waiting_Room(s));
	}

	public static int Minimum_Number_of_Chairs_in_a_Waiting_Room(String s) {
		int c=0;
		int max=0;
		
		for (int i = 0; i < s.length(); i++) {
			char ch= s.charAt(i);
			if (ch=='E') {
				c++;
			}else {
				c--;
			}
			
			max= Math.max(max, c);
		}
		
		return max;
	}
}
