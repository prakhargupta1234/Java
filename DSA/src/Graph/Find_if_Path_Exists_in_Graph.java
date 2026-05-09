package Graph;

import java.util.*;

public class Find_if_Path_Exists_in_Graph {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public   boolean validPath(int n, int[][] edges, int source, int destination) {
		
		HashMap<Integer,HashMap<Integer, Integer>> map= new HashMap<Integer, HashMap<Integer,Integer>>();
		for (int i = 0; i <n; i++) {
			map.put(i, new HashMap<>());
		}
		//add edge
		for (int i = 0; i < edges.length; i++) {
			int v1= edges[i][0];
			int v2= edges[i][1];
			
			map.get(v1).put(v2, -1);
			map.get(v2).put(v1, -1);
		}
		Queue<Integer> q= new LinkedList<Integer>();
		Set<Integer> set = new HashSet<Integer>();
		q.add(source);
		while (!q.isEmpty()) {
			int r= q.poll();
			if (set.contains(r)) {
				continue;
			}
			set.add(r);
			
			if (r==destination) {
				return true;
			}
			
			for (int  nbrs :map.get(r).keySet()) {
				if (!set.contains(nbrs)){
					q.add(nbrs);
				}
			}
			
			
		}
		
		return false;
		
	}
}
