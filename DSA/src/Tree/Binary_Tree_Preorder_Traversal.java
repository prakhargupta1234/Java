package Tree;

import java.util.ArrayList;
import java.util.List;


public class Binary_Tree_Preorder_Traversal {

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
		public List<Integer> preorderTraversal(TreeNode root) {
			List<Integer> ll = new ArrayList<>();
			Binary_Tree_Preorder_Traversal(root,ll);
			return ll;
		}

		public void Binary_Tree_Preorder_Traversal(TreeNode root, List<Integer> ll) {
			if (root==null) {
				return;
			}

			ll.add(root.val);
			Binary_Tree_Preorder_Traversal(root.left, ll);
			Binary_Tree_Preorder_Traversal(root.right, ll);
			
			
			
		}
	}


}
