package JavaException;

public class Generic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Gener<Integer,String> g = new Gener<>(12, "Ram");
		System.out.println(g.getID());

	}
	

}

class Gener<I,N>{
	I id;
	N name;
	public Gener(I id , N name) {
		this.id = id;
		this.name= name;
	}
	I getID() {
		return id;
	}
}
