package Solve;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Anton_and_Polyhedrons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		//String [] arr= new String[n];
		int c=0;
		Map<String , Integer> map= new HashMap<>();
		map.put("Tetrahedron", 4);
		map.put("Cube", 6);
		map.put("Octahedron", 8);
		map.put("Dodecahedron", 12);
		map.put("Icosahedron", 20);
		for (int i = 0; i < n; i++) {
			String s= sc.next();
			c= c+(map.get(s));
		}
		System.out.println(c);
	}

}
