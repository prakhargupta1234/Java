package Lec16;

public class board_path {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 4;
		// System.out.println(print(n,0,""));
		print(n, 0, "");

	}

	public static void print(int n, int curr, String ans) {
		// TODO Auto-generated method stub
		if (curr == n) {
			System.out.println(ans);
			return ;
		}
		if (curr > n) {
			return ;
		}
		print(n, curr + 1, ans + 1);
		print(n, curr + 2, ans + 2);
		print(n, curr + 3, ans + 3);

	}

//	public static int print(int n, int curr, String ans) {
//		// TODO Auto-generated method stub
//		if (curr==n) {
//			System.out.println(ans);
//			return 1;
//		}
//		if (curr>n) {
//			return 0;
//		}
//		int a=print(n, curr+1, ans+1);
//		int b=print(n, curr+2, ans+2);
//		int c= print(n, curr+3, ans+3);
//		return a+b+c;
//		
//	}

}
