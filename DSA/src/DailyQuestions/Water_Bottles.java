package DailyQuestions;

public class Water_Bottles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x= 15;
		int y=4;
		System.out.println(Water_Bottles(x, y));
	}

	public static int Water_Bottles(int numBottles, int numExchange) {
		if (numBottles<numExchange) {
			return numBottles;
		}
		
		int  ans= numBottles;
		while (numBottles/numExchange>0) {
			int x= numBottles/numExchange;
			int y= numBottles%numExchange;
			ans= ans+x;
			numBottles= x+y;
		}
		return ans;
	}
}
