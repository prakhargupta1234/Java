package Tree;

import Tree.Same_Tree.TreeNode;

public class Balanced_Binary_Tree {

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
		public boolean isBalanced(TreeNode root) {
				if (root==null) {
					return true;
				}
				int left = maxDepth(root.left);
				int right = maxDepth(root.right);
				int diff = Math.abs(right - left);
				if (diff > 1) {
					return false;
				}
				return isBalanced(root.left)&&isBalanced(root.right);
		}

		public int maxDepth(TreeNode root) {
				if (root == null) {
					return 0;
				}
				int lh = maxDepth(root.left);
				int rh = maxDepth(root.right);
				return Math.max(lh, rh) + 1;
		}
	}
}
