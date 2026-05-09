package Math;

import java.util.ArrayList;
import java.util.List;

public class Pascal_s_Triangle_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=3;
		System.out.println(Pascal_s_Triangle_II(n));
	}

	public static List<Integer> Pascal_s_Triangle_II(int row) {
		List<Integer> ll = new ArrayList<Integer>();
		long ncr=1;
		int i=0;
		while (i<=row) {
			ll.add((int)ncr);
			ncr= (row-i)*ncr/(i+1);
			i++;
		}
		
		return ll;
	}
}
