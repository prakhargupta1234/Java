package Time_Interval;

public class Determine_if_Two_Events_Have_Conflict {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr1 = { "01:15", "02:00" };
		String[] arr2 = { "02:00", "03:00" };
		System.out.println(Determine_if_Two_Events_Have_Conflict(arr1, arr2));
	}

	public static boolean Determine_if_Two_Events_Have_Conflict(String[] arr1, String[] arr2) {

		int x1 = Integer.parseInt(arr1[0].replace(":", ""));
		int x3 = Integer.parseInt(arr1[1].replace(":", ""));
		int x2 = Integer.parseInt(arr2[0].replace(":", ""));
		int x4 = Integer.parseInt(arr2[1].replace(":", ""));

		if ((x1 <= x4 && x2 <= x3)) {
			return true;
		} else {
			return false;
		}

	}
}
