package Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.*;

import Tree.Binary_Tree_Level_Order_Traversal.TreeNode;

public class Binary_Tree_Level_Order_Traversal_II {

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
		public List<List<Integer>> levelOrderBottom(TreeNode root) {

			Queue<TreeNode> q = new LinkedList<>();
			List<List<Integer>> ans = new ArrayList<List<Integer>>();

			if (root == null) {
				return ans;
			}
			q.add(root);

			while (!q.isEmpty()) {
				List<Integer> ll = new ArrayList<Integer>();
				int n = q.size();
				for (int i = 0; i < n; i++) {

					TreeNode nn = q.poll();
					ll.add(nn.val);

					if (nn.left != null) {
						q.add(nn.left);
					}
					if (nn.right != null) {
						q.add(nn.right);
					}
				}

				ans.add(new ArrayList<Integer>(ll));

			}
            Collections.reverse(ans);
			return ans;
		}
	}
}
