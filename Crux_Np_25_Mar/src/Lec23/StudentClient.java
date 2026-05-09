package Lec23;

import java.util.ArrayList;

public class StudentClient {
	public static void main(String[] args) {
		
		ArrayList< Integer>li= new ArrayList<Integer>();
		ArrayList< Integer>li1= new ArrayList<Integer>();
		
		Student s1= new Student();//instance create kerna or object create kerna 
		//s1--> reference variable
		s1.name= "Raju";
		s1.age=12;
		
		
		Student s2= new Student();
		s2.name="raj";
		s2.age=32;
		Student s3= new Student();
		Student s4= new Student();
		s1.IntroduceYourself();
		s2.IntroduceYourself();
		s1.sayHey("Raj");
		Student.Mentorname(s1);
		
	}
	static {
		System.out.println("Client ");
	}

}
