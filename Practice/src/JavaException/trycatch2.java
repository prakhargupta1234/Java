// Write a Java program to create a method that takes an integer as a parameter
// and throws an exception if the number is odd.
package JavaException;

public class trycatch2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			parameter(5);
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
		

	}
	
	
	
	static void parameter(int a) {
		if(a%2==0) {
			System.out.println("Even");
		}else {
			throw new IllegalArgumentException("Odd Value");
		}
	}

}
