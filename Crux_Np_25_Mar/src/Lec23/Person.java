package Lec23;

public class Person {
	// constructor;

	private String name = "Raju";
	private int age = 20;

	public Person() {

	}

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {

		try {
			if (age < 0) {
				throw new Exception("-ve age nhi hota h");

			}

			this.age = age;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("always executed");
		}
	}

//	public void setAge(int age) throws Exception {
//		if (age<0) {
//			throw new Exception("-ve age nhi hota h");
//		
//		}
//		
//		this.age = age;
//	}

}
