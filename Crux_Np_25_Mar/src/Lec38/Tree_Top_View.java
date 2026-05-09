package Lec38;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

public class Tree_Top_View {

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
		class Pair{
			TreeNode nn;
			int vd;
			public Pair(TreeNode nn, int vd) {
				this.nn= nn;
				this.vd= vd;
			}
		}

		public List<Integer> TopView(TreeNode root) {
			Queue<Pair> q= new LinkedList<>();
			q.add(new Pair(root, 0));
			TreeMap< Integer, Integer> map = new TreeMap<Integer, Integer>();
			while (!q.isEmpty()) {
				Pair p = q.poll();
				TreeNode node = p.nn;
				int vd= p.vd;
				if (!map.containsKey(vd)) {
					map.put(vd, node.val);
				}
				if (node.left!= null) {
					q.add(new Pair(root, vd-1));
				}
				
				if (node.right!= null) {
					q.add(new Pair(root, vd-1));
				}
			}
			List<Integer> ll = new ArrayList<Integer>();
			for (int key : map.keySet()) {
				ll.add(map.get(key));
			}
			
			return ll;
			
		}
	}
}
