package Lec31;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;


public class BinaryTree {
	private class Node {
		int val;
		Node left;
		Node right;

		public Node(int val) {
			this.val = val;
		}
	}

	private Node root;
	Scanner sc = new Scanner(System.in);

	public BinaryTree() {
		root = createTree();
	}

	private Node createTree() {
		int val = sc.nextInt();
		Node nn = new Node(val);
		boolean hlc = sc.nextBoolean();
		if (hlc) {
			nn.left = createTree();
		}

		boolean hrc = sc.nextBoolean();
		if (hrc) {
			nn.right = createTree();
		}
		return nn;

	}

	public void display() {
		display(root);
	}

	private void display(Node node) {

		if (node == null) {
			return;
		}

		String s = "<--" + node.val + "-->";

		if (node.left != null) {
			s = node.left.val + s;
		} else {
			s = "." + s;
		}

		if (node.right != null) {
			s = s + node.right.val;
		} else {
			s = s + ".";
		}

		System.out.println(s);

		display(node.left);
		display(node.right);

	}

	public int max() {
		return max(root);
	}
	private int max(Node nn) {
		if (nn == null) {
			return Integer.MIN_VALUE;
		}

		int left = max(nn.left);
		int right = max(nn.right);

		return Math.max(nn.val, Math.max(left, right));

	}
	
	public boolean find(int item) {

		return find(root, item);
	}


	private boolean find(Node node, int item) {

		if (node == null) {
			return false;
		}

		if (node.val == item) {
			return true;
		}

		boolean left = find(node.left, item);
		boolean right = find(node.right, item);
		return left || right;
	}

	public int ht() {
		return ht(root);
	}

	// height --> maximum distance betwwn rootnode to leaf
	private int ht(Node node) {
		if (node == null) {
			return -1;
		}

		int lh = ht(node.left);
		int rh = ht(node.right);
		return Math.max(lh, rh) + 1;
	}

	// Tree traversal

	public void PreOrder() {
		PreOrder(this.root);
		System.out.println();
	}

	private void PreOrder(Node nn) {
		// TODO Auto-generated method stub
		if (nn == null) {
			return;
		}

		System.out.println(nn.val + " ");
		PreOrder(nn.left);
		PreOrder(nn.right);
	}

	public void PostOrder() {
		PostOrder(this.root);
		System.out.println();
	}

	private void PostOrder(Node nn) {
		// TODO Auto-generated method stub
		if (nn == null) {
			return;
		}

		PostOrder(nn.left);
		PostOrder(nn.right);
		System.out.println(nn.val + " ");
	}

	public void InOrder() {
		InOrder(this.root);
		System.out.println();
	}

	private void InOrder(Node nn) {
		// TODO Auto-generated method stub
		if (nn == null) {
			return;
		}

		InOrder(nn.left);
		System.out.println(nn.val + " ");
		InOrder(nn.right);

	}

	public void LevelOrder() {
		Queue<Node> q=  new LinkedList<>();
		q.add(root);
		while (!q.isEmpty()) {
			Node r= q.poll();
			System.out.println(r.val);
			
			if (r.left!= null) {
				q.add(r.left);
			}
			
			if (r.right!= null) {
				q.add(r.right);
			}
		}
		System.out.println();
	}

}
