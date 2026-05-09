package Graph;

import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class All_Paths_From_Source_to_Target {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	static HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<Integer, HashMap<Integer, Integer>>();

	public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
	 
		for (int i = 0; i < graph.length; i++) {
			map.put(i, new HashMap<>());
		}
		// add edge
		for (int i = 0; i < graph.length; i++) {
			for (int v2 : graph[i]) {
                map.get(i).put(v2, -1);
            }
		}
		int source = 0;
		int destination = graph.length - 1;
		List<Integer> ll=  new ArrayList<Integer>();
		Set<Integer> visited= new HashSet<Integer>();
		ll.add(source);
		All_Paths_From_Source_to_Target(source, destination,visited , ll);
		return answ;
	}

	static List<List<Integer>> answ = new ArrayList<List<Integer>>();

	public void All_Paths_From_Source_to_Target(int src, int des, Set<Integer> visited, List<Integer> ll) {
		if (src == des) {

			answ.add(new ArrayList<Integer>(ll));
			return;
		}
		visited.add(src);
		for (int nbrs : map.get(src).keySet()) {
			if (!visited.contains(nbrs)) {
				ll.add(src);
				All_Paths_From_Source_to_Target(nbrs, des, visited, ll);
				ll.remove(ll.size()-1);
			}
		}

		visited.remove(src);

	}

}
