package HashTable;

public class Integer_to_Roman {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 9;
		System.out.println(Integer_to_Roman(n));
	}

	public static String Integer_to_Roman(int num) {
		StringBuilder sb = new StringBuilder();
		process(sb, "", "M", "", num / 1000);
		num = num % 1000;

		process(sb, "M", "C", "D", num / 100);
		num = num % 100;

		process(sb, "C", "X", "L", num / 10);
		num = num % 10;

		process(sb, "X", "I", "V", num);
		return sb.toString();
	}

	private static void process(StringBuilder sb, String major, String minor, String middle, int i) {

		if (i <= 3) {
			for (int j = 1; j <= i; j++) {
				sb.append(minor);
			}
		} else if (i == 4) {
			sb.append(minor);
			sb.append(middle);
		} else if (i == 5) {
			sb.append(middle);
		} else if (i > 5 && i <= 8) {
			sb.append(middle);
			for (int j = 6; j <= i; j++) {
				sb.append(minor);
			}
		} else if (i == 9) {
			sb.append(minor);
			sb.append(major);
		}

	}

}
