package Lec6;

import java.util.Scanner;

public class cel_to_fer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// C = (5/9)(F – 32) 
		Scanner sc = new Scanner(System.in);
		int  min= sc.nextInt();
     	int  max= sc.nextInt();
     	int step= sc.nextInt();
     	
     	for(int f = min ; f<=max; f+=step) {
     		int c = (int)((5.0f / 9.0f) * (f - 32));
     		System.out.println(f+" "+c);
     		
     		
    
     		
     	}
	

	}

}
