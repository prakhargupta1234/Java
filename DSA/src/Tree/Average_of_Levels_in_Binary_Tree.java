package Tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import Tree.Binary_Tree_Level_Order_Traversal_II.TreeNode;

public class Average_of_Levels_in_Binary_Tree {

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
	    public List<Double> averageOfLevels(TreeNode root) {
	        
	    	List<Double> ans= new ArrayList<Double>();
	    	Queue<TreeNode> q = new LinkedList<>();
		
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

				double sum =0;
				for (int i = 0; i < ll.size(); i++) {
					sum = sum+ ll.get(i);
				}
				double key = (double)sum/ll.size();
		
				ans.add(key);

				

			}
           return ans;
			
	    }
	}
}
