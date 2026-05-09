package Lec35;

import java.util.*;

public class Car_Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car[] arr = new Car[5];
		arr[0] = new Car(200, 10, "White");// P S C
		arr[1] = new Car(1000, 20, "Black");
		arr[2] = new Car(345, 3, "Yellow");
		arr[3] = new Car(34, 89, "Grey");
		arr[4] = new Car(8907, 6, "Red");
		//sort(arr);
		Arrays.sort(arr,new Comparator<Car>() {

			@Override
			public int compare(Car o1, Car o2) {
				// TODO Auto-generated method stub
				if (o1.price==o2.price) {
					return o1.color.compareTo(o2.color);
				}else {
					return o1.price-o2.price;
				}
				
			}
			
		});
		
		
		Arrays.sort(arr,new Comparator<Car>() {

			@Override
			public int compare(Car o1, Car o2) {
				// TODO Auto-generated method stub
				return o2.speed-o1.speed;
				
			}
			
		});
		Display(arr);

	}

	public static <T> void Display(T[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	public static <T extends Comparable<T>> void sort(T[] arr) {

		for (int turn = 1; turn < arr.length; turn++) {
			for (int i = 0; i < arr.length - turn; i++) {
				if (arr[i].compareTo(arr[i + 1]) > 0) {
					T temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}
		}
	}

}
