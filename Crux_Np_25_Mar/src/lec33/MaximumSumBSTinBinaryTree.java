package lec33;

import lec33.Validate_Binary_Search_Tree.BSTPaire;
import lec33.Validate_Binary_Search_Tree.TreeNode;

public class MaximumSumBSTinBinaryTree {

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
		public int maxSumBST(TreeNode root) {
			return ValidBST(root).ans;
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
			sbp.sum= lbp.sum+rbp.sum+root.val;
			sbp.isbst=lbp.isbst && rbp.isbst && lbp.max<root.val&& rbp.min>root.val;
			if (sbp.isbst) {
				sbp.ans= Math.max(lbp.ans, Math.max(rbp.ans, sbp.sum));
			}else {
				sbp.ans= Math.max(lbp.ans, rbp.ans);
			}
			return sbp;
		}
	}

	class BSTPaire {
		Long min = Long.MAX_VALUE;
		Long max = Long.MIN_VALUE;
		boolean isbst = true;
		int sum =0;
		int ans=0;
		
	}

}
