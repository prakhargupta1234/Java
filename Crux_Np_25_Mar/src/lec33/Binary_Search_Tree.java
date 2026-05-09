package lec33;

public class Binary_Search_Tree {
	class Node {
		int val;
		Node left;
		Node right;

		public Node(int val) {
			this.val = val;
		}
	}

	private Node root;
	public 	Binary_Search_Tree(int[] in) {
		root = CreateTree(in, 0, in.length-1);
	}
	private Node CreateTree(int[] in, int si, int ei) {
		// TODO Auto-generated method stub
		if (si<ei) {
			return null;
		}
		
		int mid=(si+ei)/2;
		Node nn= new Node(mid);
		nn.left= CreateTree(in, si, mid-1);
		nn.right= CreateTree(in, mid+1, ei);
		return nn;
		
	}
}
