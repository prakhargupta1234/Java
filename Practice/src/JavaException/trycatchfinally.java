//finally block always excuted 
package JavaException;

public class trycatchfinally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			// int i =5/0;
			int i =5/2;
			System.out.println(i);
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}finally {
			System.out.println("Finally block always executed ");
		}
	}

}
