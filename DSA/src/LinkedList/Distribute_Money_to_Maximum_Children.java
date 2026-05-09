package LinkedList;

public class Distribute_Money_to_Maximum_Children {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int money = 8;
		int childrem = 3;
		System.out.println(Distribute_Money_to_Maximum_Children(money, childrem));
	}

	public static int Distribute_Money_to_Maximum_Children(int money, int children) {
		if (children > money) {
			return -1;
		}
		
		if (money==4&&children==1) {
			return -1;
		}
		
		if (money>8*children) {
			return children-1;
		}
		
		money= money-children;
		
		int ans= money/7;
		if (ans== children-1&& money%7==3) {
			return ans-1;
		}
		
		return ans;
	}

}
