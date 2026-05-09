package lec33;

import com.sun.source.tree.Tree;

import lec33.Delete_Node_in_a_BST.TreeNode;

public class Validate_Binary_Search_Tree {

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
		public boolean isValidBST(TreeNode root) {
			return ValidBST(root).isbst;
		}

		public BSTPaire ValidBST(TreeNode root) {
			
			if (root==null) {
				return new BSTPaire();
			}
			
			BSTPaire lbp=ValidBST(root.left);
			BSTPaire rbp=ValidBST(root.right);
			BSTPaire sbp=new BSTPaire();
			
			sbp.min= Math.min(root.val, Math.min(lbp.min, rbp.min));
			sbp.max= Math.max(root.val, Math.max(lbp.max, rbp.max));
			
			sbp.isbst=lbp.isbst && rbp.isbst && lbp.max<root.val&& rbp.min>root.val;
			return sbp;
		}
	}

	class BSTPaire {
		Long min = Long.MAX_VALUE;
		Long max = Long.MIN_VALUE;
		boolean isbst = true;
	}

}
