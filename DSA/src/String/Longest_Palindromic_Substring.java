package String;

public class Longest_Palindromic_Substring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "babad";
		System.out.println(Longest_Palindromic_Substring(s));
	}

	public static String Longest_Palindromic_Substring(String s) {
		int oddstart = 0;
		int oddend = 0;
		int evenstart = 0;
		int evenend = 0;
		int oddmax = 0;
		int evenmax = 0;
		
		for (int axis = 0; axis < s.length(); axis++) {
			int orbit = 0;
			for (; axis - orbit >= 0 && axis + orbit < s.length(); orbit++) {
				if (s.charAt(axis - orbit) != s.charAt(axis + orbit)) {
					break;
				}
				  int currLen = (axis + orbit) - (axis - orbit) + 1;
	                if (currLen > oddmax) {
	                    oddmax = currLen;
	                    oddstart = axis - orbit;
	                    oddend = axis + orbit;
	                }
			}

		}

		for (double axis = 0.5; axis < s.length(); axis++) {
			Double orbit = 0.5;
			for (; axis - orbit >= 0 && axis + orbit < s.length(); orbit++) {
				if (s.charAt((int) (axis - orbit)) != s.charAt((int) (axis + orbit))) {
					break;
				}
				int currLen = (int)((axis + orbit) - (axis - orbit) + 1);
                if (currLen > evenmax) {
                    evenmax = currLen;
                    evenstart = (int)(axis - orbit);
                    evenend = (int)(axis + orbit);
                }
			}

		}
		 if (oddmax >= evenmax) {
	            return s.substring(oddstart, oddend + 1);
	        } else {
	            return s.substring(evenstart, evenend + 1);
	        }
	}
}
