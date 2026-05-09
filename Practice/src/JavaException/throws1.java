package JavaException;

public class throws1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int i = message(0);
			int c= 5/i;
			System.out.println(c);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}

	}
	static int message(int n ) throws Exception  {
		return n;
	}
}
