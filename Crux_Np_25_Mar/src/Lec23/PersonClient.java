package Lec23;

public class PersonClient {

	public static void main(String[] args) {// throws Exception {
		// TODO Auto-generated method stub
		//Person p  = new Person();  //Person()--> constructor calling Default constructor
		System.out.println("Hey");
		Person p  = new Person("Raju",27);
		
		p.setAge(-90);
		System.out.println(p.getName()+" "+p.getAge());

	}

}
