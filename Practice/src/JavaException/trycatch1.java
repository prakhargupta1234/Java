package JavaException;

public class trycatch1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		try
		{
			int c = 5/0;
			System.out.println(c);
		}catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("Hello");

	}

}
