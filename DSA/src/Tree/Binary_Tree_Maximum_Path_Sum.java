package Tree;

import com.sun.tools.javac.resources.legacy;

import Tree.Maximum_Depth_of_Binary_Tree.TreeNode;
import lec33.MaximumSumBSTinBinaryTree.BSTPaire;

public class Binary_Tree_Maximum_Path_Sum {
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
		public int maxPathSum(TreeNode root) {
			return ValidBST(root).ans;
		}

		public BSTPaire ValidBST(TreeNode root) {
			
			if (root==null) {
				return new BSTPaire(0,Integer.MIN_VALUE);
			}
			
			BSTPaire lbp=ValidBST(root.left);
			BSTPaire rbp=ValidBST(root.right);

			
			
			 int sum= Math.max(lbp.sum,rbp.sum)+root.val;
			sum = Math.max(sum, 0);
			
			int ans= Math.max(lbp.ans, rbp.ans);
			ans= Math.max(ans, root.val+Math.max(lbp.sum, 0)+Math.max(rbp.sum, 0));
			
			  return new BSTPaire(sum,ans);
		}
	}

	class BSTPaire {
		int sum =Integer.MIN_VALUE;
		int ans=Integer.MAX_VALUE;
		
		public BSTPaire(int sum, int ans) {
			this.sum= sum;
			this.ans= ans;
		}
	}

	
}
