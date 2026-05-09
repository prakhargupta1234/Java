package Lec23;

public class Student {
	String name;
	int age;

	public  void IntroduceYourself() {
		System.out.println("My name is "+name +"age is "+age+".");

	}
	public  void sayHey(String name) {
		System.out.println(this.name+" Say Hey "+name);
	}
	public static  void Mentorname(Student s) {
		System.out.println("Monu Bhaiya "+s.name);
	}
	static {
		System.out.println("HJI 11");
	}
	
	static {
		System.out.println("HJI 12");
	}
}
