package Math;

public class Find_Closest_Person {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 1;
		int y = 5;
		int z = 3;
		System.out.println(Find_Closest_Person(x, y, z));

	}

	public static int Find_Closest_Person(int x, int y, int z) {

		if (x==y&& y==z) {
			return 0;
			
		}else if (x==z) {
			return 1;
		}else if (y==z) {
			return 2;
		}
		while (true) {
			if (x>z) {
				x-=1;
			}else {
				x+=1;
			}
			
			if (y>z) {
				y-=1;
			}else {
				y+=1;
			}
			
			if (x==y&& y==z) {
				return 0;
				
			}else if (x==z) {
				return 1;
			}else if (y==z) {
				return 2;
			}
		}
	}

}
