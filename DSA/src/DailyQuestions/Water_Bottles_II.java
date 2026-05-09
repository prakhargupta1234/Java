package DailyQuestions;

public class Water_Bottles_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x= 10;
		int y= 3;
		System.out.println(Water_Bottles_II(x, y));
	}
	public static int Water_Bottles_II(int numBottles, int numExchange) {
		if (numBottles<numExchange) {
			return numBottles;
		}
		
		int total = 0;
		int full=numBottles;
		int empty=0;
		int exchange = numExchange;
		
		while (full>0|| empty>=exchange) {
			total = total+full;
			empty= empty+full;
			full=0;
			
			if (empty>= exchange) {
				empty= empty-exchange;
				full=1;
				exchange++;
			}else {
				break;
			}
		}
		
		return total;
	}
}
