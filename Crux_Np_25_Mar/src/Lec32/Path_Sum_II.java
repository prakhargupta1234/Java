package Lec32;
import java.util.*;
public class Path_Sum_II {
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
		 public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
		        
		    
		 }

		public boolean PathSum(TreeNode root, int targetSum) {
			if (root==null) {
				return false;
			}
			
			if (root.left==null&&root.right==null) {
				return targetSum- root.val==0;
			}
			
			boolean left= PathSum(root.left, targetSum-root.val);
			boolean right= PathSum(root.right, targetSum-root.val);
			return left|| right;
		}
	}

}
