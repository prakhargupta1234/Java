package Tree;

import Tree.Maximum_Depth_of_Binary_Tree.TreeNode;

public class Minimum_Depth_of_Binary_Tree {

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
	
	class Solution {
		
		 public int minDepth(TreeNode root) {
		        int left= maxDepth(root.left);
		        int right= maxDepth(root.right);
		        return Math.min(left, right)+1;
		    }
	    public static  int maxDepth(TreeNode root) {
	        if (root==null) {
				return -1;
			}
	        int lh= maxDepth(root.left);
	        int rh= maxDepth(root.right);
	        return Math.max(lh, rh)+1;
	    }
	}
}
