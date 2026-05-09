package JavaException;

public class throw1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		try {
			int i =5/0;
			throw new ArithmeticException("invalid");
			
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
