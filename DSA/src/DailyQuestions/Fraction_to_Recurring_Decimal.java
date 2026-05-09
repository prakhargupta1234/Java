package DailyQuestions;

import java.util.HashMap;

public class Fraction_to_Recurring_Decimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static String Fraction_to_Recurring_Decimal(int num, int de) {
		if (num==0) {
			return "0";
		}
		
		StringBuilder ans= new StringBuilder();
		if ((num<0)^(de<0)) {
			ans.append("-");
		}
		
		long n = Math.abs((int)num);
		long d= Math.abs((int)de);
		
		long q= n/d;
		long rem= n%d;
		ans.append(q);
		if (rem==0) {
			
			return ans.toString();
			
		}else {
			HashMap<Long, Integer> map= new HashMap<Long, Integer>();
			ans.append(".");
			while (rem!=0) {
				if (map.containsKey(rem)) {
					int idx= map.get(rem);
					ans.insert(idx, "(");
					ans.append(")");
					break;
				}else {
					map.put(rem, ans.length());
					rem= rem*10;
					q= rem/d;
					rem = rem%d;
					ans.append(q);
				}
			}
		}
		
		return ans.toString();
	}
}
