package Lec1;

public class Lottery_Game {
	public static void main(String[] args) {
		int l = 87;
		
		if(l>=15 && l<=20) {
			System.out.println("Bike");
		}
		
		else if(l>=50 && l<=80) {
			System.out.println("Cycle");
		}
		else if(l>=100 && l<=200) {
			System.out.println("Car");
		}
		else if(l>=250 && l<=300) {
			System.out.println("MAC BOOK");
		}
		else if(l>=1200 && l<=1400) {
			System.out.println("Kurkure");
		}
		else {
			System.out.println("Happy Birthday..!!");
		}
		

	}
}
