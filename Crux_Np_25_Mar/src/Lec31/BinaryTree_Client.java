package Lec31;

public class BinaryTree_Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BinaryTree bt= new BinaryTree();
		//10 true 20 true 40 false false false true 30 false true 50 false false
		bt.display();
		System.out.println(bt.max());
		System.out.println(bt.find(54));
		
		
	}

}
