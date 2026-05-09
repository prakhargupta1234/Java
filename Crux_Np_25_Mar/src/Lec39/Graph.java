package Lec39;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graph {

	private HashMap<Integer, HashMap<Integer, Integer>> map;

	public Graph(int v) {
		map = new HashMap<Integer, HashMap<Integer, Integer>>();
		for (int i = 1; i <= v; i++) {
			map.put(i, new HashMap<>());
		}
	}

	public void AddEdge(int v1, int v2, int cost) {

		map.get(v1).put(v2, cost);
		map.get(v2).put(v1, cost);

	}

	public boolean containsEdge(int v1, int v2) {
		return map.get(v1).containsKey(v2);
	}

	public boolean containsvertex(int v1) {
		return map.containsKey(v1);
	}

	public int noofEdge() {
		int sum = 0;
		for (int v : map.keySet()) {
			sum = sum + map.get(v).size();
		}
		return sum / 2;
	}

	public void removeEdge(int v1, int v2) {
		map.get(v1).remove(v2);
		map.get(v2).remove(v1);
	}

	public void removevertex(int v1) {
		for (int nbrs : map.get(v1).keySet()) {
			map.get(nbrs).remove(v1);
		}
		map.remove(v1);
	}

	public void display() {
		for (int v : map.keySet()) {
			System.out.println(v + " " + map.get(v));
		}
	}

	public boolean hasPath(int src, int des, HashSet<Integer> visited) {
		if (src == des) {
			return true;
		}
		visited.add(src);
		for (int nbrs : map.get(src).keySet()) {
			if (!visited.contains(nbrs)) {
				boolean ans = hasPath(nbrs, des, visited);
				if (ans) {
					return true;
				}
			}
		}

		return false;
	}

	public void PrinntPath(int src, int des, HashSet<Integer> visited, String ans) {
		if (src == des) {
			System.out.println(ans + des);
			return;
		}
		visited.add(src);
		for (int nbrs : map.get(src).keySet()) {
			if (!visited.contains(nbrs)) {
				PrinntPath(nbrs, des, visited, ans + src);

			}
		}

		visited.remove(src);

	}

	public boolean BFS(int src, int des) {
		Queue<Integer> q = new LinkedList<Integer>();
		HashSet<Integer> visited = new HashSet<Integer>();
		q.add(src);

		while (!q.isEmpty()) {
			int r = q.poll();
			if (visited.contains(r)) {
				continue;
			}
			visited.add(r);
			if (r == des) {
				return true;
			}

			for (int nbrs : map.get(r).keySet()) {
				if (!visited.contains(nbrs)) {
					q.add(nbrs);
				}
			}

		}
		return false;
	}

	public boolean DFS(int src, int des) {
		Stack<Integer> st = new Stack<Integer>();
		HashSet<Integer> visited = new HashSet<Integer>();
		st.add(src);

		while (!st.isEmpty()) {
			int r = st.pop();
			if (visited.contains(r)) {
				continue;
			}
			visited.add(r);
			if (r == des) {
				return true;
			}

			for (int nbrs : map.get(r).keySet()) {
				if (!visited.contains(nbrs)) {
					st.push(nbrs);
				}
			}

		}
		return false;
	}

	public void BFT() {
		
		Queue<Integer> q = new LinkedList<>();
		HashSet<Integer> visited = new HashSet<>();
		for (int src : map.keySet()) {// 1,2,3,4,5,6,7
			if (visited.contains(src)) {
				continue;
			}
			q.add(src);
			while (!q.isEmpty()) {
				// 1. remove
				int r = q.poll();
				// 2. Ignore if Already visited
				if (visited.contains(r)) {
					continue;
				}
				// 3. Marked visited
				visited.add(r);
				// 4. self Work
				System.out.print(r + " ");
				// 5. Add Unvisited nbrs
				for (int nbrs : map.get(r).keySet()) {
					if (!visited.contains(nbrs)) {
						q.add(nbrs);
					}
				}
			}
		}
		System.out.println();
	}
	
	
	public void DFT() {
		Stack<Integer> st = new Stack<Integer>();
		HashSet<Integer> visited = new HashSet<Integer>();
		for (int src : map.keySet()) {
		
			st.add(src);

			while (!st.isEmpty()) {
				int r = st.pop();
				if (visited.contains(r)) {
					continue;
				}
				visited.add(r);
				System.out.println(r+" ");

				for (int nbrs : map.get(r).keySet()) {
					if (!visited.contains(nbrs)) {
						st.push(nbrs);
					}
				}

			}
		}
		
	}

}
