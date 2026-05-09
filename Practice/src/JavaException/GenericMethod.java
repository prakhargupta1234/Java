package JavaException;

public class GenericMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		namePrint(1234);
		
	}
	
	static<T>  void namePrint(T data) {
		System.out.println(data);
	}

}
