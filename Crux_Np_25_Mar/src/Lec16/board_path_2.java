package Lec16;

public class board_path_2 {


		public static void main(String[] args) {
			// TODO Auto-generated method stub
			int n =4;
			System.out.println(print(n,0,""));

		}
		

		public static int print(int n, int curr, String ans) {
			// TODO Auto-generated method stub
			if (curr==n) {
				System.out.println(ans);
				
				return 1;
			}
			if (curr>n) {
				return 0;
			}
			int c =0;
			for (int dice = 1; dice <= 3; dice++) {
				 c =c+print(n, curr+dice, ans+dice);
			}
			return c;
			
//			print(n, curr+2, ans+2);
//			print(n, curr+3, ans+3);
			
		}

	}
