package Lec34;

public class Generice_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer[] arr = { 1, 2, 3, 4, 5, 6 };
		Display(arr);
		String[] ans= {"1","2"};
		Display(ans);
	}

	public static <t>void Display(t[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		
		System.out.println();
	}
	
	
	public static <t>t get(t[] arr) {
		return arr[0];
	}

}
