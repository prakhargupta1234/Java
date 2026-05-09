package Lec35;

public class Car<T> {//implements Comparable<Car>{

	int price;
	int speed;
	String color;

	public Car() {
		// TODO Auto-generated constructor stub
	}

	public Car(int price, int speed, String color) {
		// TODO Auto-generated constructor stub
		this.price = price;
		this.speed = speed;
		this.color = color;
	}
	@Override
	public String toString() {
		return "P "+price+" S "+speed+" C "+color;
	}

	
//	@Override
//	public int compareTo(Car o) {
//		//return this.price-o.price;
//		return o.speed-this.speed;
//		//return this.color.compareTo(o.color);
//	}
}
