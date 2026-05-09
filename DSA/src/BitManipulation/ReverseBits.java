package BitManipulation;

public class ReverseBits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 43261596;
		System.out.println(ReverseBits(n));
	}

	public static int ReverseBits(int n) {
		String ans="";
		int x= n;
		while (x>0) {
			if ((x&1)!=0) {
				ans= "1"+ans;
			}else {
				ans= "0"+ ans;
			}
			x>>=1;
		}
		
		if (ans.length()<32) {
			int c= 32- ans.length();
			while (c>0) {
				ans= "0"+ ans;
				c--;
			}
		}
		
		int pos=0;
		long rv=0;
		for (int i = 0; i < ans.length(); i++) {
			char ch= ans.charAt(i);
			if (ch=='1') {
				rv=rv+(1<<pos);
			}
			pos++;
			
		}
		
		
		System.out.println(ans);
		return (int)rv;
	}
}
