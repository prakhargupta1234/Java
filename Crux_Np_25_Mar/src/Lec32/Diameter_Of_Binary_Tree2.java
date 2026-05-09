package Lec32;

import Lec32.Diameter_Of_Binary_Tree.TreeNode;

public class Diameter_Of_Binary_Tree2 {

	public class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}
class diapair{
	int ld=0;
	int hi=-1;
}


	class Solution {
		public int diameterOfBinaryTree(TreeNode root) {
			return diameter(root).ld;
		} 
		
		public diapair diameter(TreeNode root) {
			if (root==null) {
				return new diapair();
			}
			
			diapair ldp= diameter(root.left);
			diapair rdp= diameter(root.right);
			int sd= ldp.hi+rdp.hi+2;
			diapair sdp = new diapair();
			sdp.hi= Math.max(ldp.hi, rdp.hi)+1;
			sdp.ld= Math.max(sd, Math.max(ldp.ld, rdp.ld));
			
			return sdp;
		}
	}
}
