package Lec7;

public class array_swap1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10, 20, 4, 9, 7};   // array hardcode kerke banana 
	  //int arr1[]= new int[] {10, 20, 4, 9, 7}; 
		System.out.println(arr[0]+" "+ arr[1]);
		Swap(arr[0], arr[1]);
		
		
		

	}

	
	public static void Swap(int a , int b) 
	{
		int temp=a; 
		b =a;
		a= temp;
		
	}
}
