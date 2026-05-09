package Lec1;

public class Lottery_Game_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int l = 187;

		if (l >= 15 && l <= 20) {
			if (l >= 15 && l <= 18) {
				System.out.println(" Hero Bike");
			} else {
				System.out.println("KTM");
			}
		}

		else if (l >= 50 && l <= 80) {
			if (l >= 50 && l <= 72) {
				System.out.println("Automatic Cycle");
			} else {
				System.out.println("Manual Cycle");
			}
		}
		
		else if (l >= 100 && l <= 200) {
			if (l >= 100 && l <= 130) {
				System.out.println("Thar");
			} else {
				System.out.println("Creta");
			}
		}
		
		else if (l >= 250 && l <= 300) {
			if (l >= 250 && l <= 280) {
				System.out.println("M1 MAC BOOK");
			} else {
				System.out.println("M2 MAC BOOK");
			}
		} 
		
		else if (l >= 1200 && l <= 1400) {
			System.out.println("Kurkure");
		} else {
			System.out.println("Happy Birthday..!!");
		}

	}

}
