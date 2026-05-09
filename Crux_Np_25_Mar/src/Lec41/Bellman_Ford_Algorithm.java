package Lec41;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Bellman_Ford_Algorithm {

	private HashMap<Integer, HashMap<Integer, Integer>> map;

	public Bellman_Ford_Algorithm(int v) {
		map = new HashMap<>();
		for (int i = 1; i <= v; i++) {
			map.put(i, new HashMap<>());

		}
	}

	public void AddEdge(int v1, int v2, int cost) {
		map.get(v1).put(v2, cost);
	}

	class EdgePair {
		int e1, e2, cost;

		public EdgePair(int e1, int e2, int cost) {
			this.cost = cost;
			this.e1 = e1;
			this.e2 = e2;
		}
	}

	public List<EdgePair> getAllEdge() {
		List<EdgePair> ll = new ArrayList<>();
		for (int e1 : map.keySet()) {
			for (int e2 : map.get(e1).keySet()) {

				int cost = map.get(e1).get(e2);
				ll.add(new EdgePair(e1, e2, cost));
			}
		}

		return ll;
	}

	public void Bellman_Ford_Algorithm() {
		List<EdgePair> ll = getAllEdge();
		int v = map.size();
		int[] dis = new int[v + 1];
		for (int i = 2; i < dis.length; i++) {
			dis[i] = 9999999;
		}

		for (int i = 1; i <= v; i++) {
			for (EdgePair e : ll) {
				if (i == v && dis[e.e2] > dis[e.e1] + e.cost) {
					System.out.println("-ve weight cycle is detected in graph");
					return;
				}
			}

			for (EdgePair e : ll) {
				if (dis[e.e2] > dis[e.e1] + e.cost) {
					dis[e.e2] = dis[e.e1] + e.cost;
				}
			}
		}

		for (int i = 1; i < dis.length; i++) {
			System.out.println(i + " " + dis[i]);
		}
	}

	public static void main(String[] args) {
		
		
		Bellman_Ford_Algorithm bf = new Bellman_Ford_Algorithm(5);
		bf.AddEdge(1, 2, 8);
		bf.AddEdge(1, 3, 4);
		bf.AddEdge(1, 4, 5);
		bf.AddEdge(2, 5, 2);   // -2 for cycle of negative weight
		bf.AddEdge(5, 2, 1);
		bf.AddEdge(3, 4, -3);
		bf.AddEdge(4, 5, 4);
	    bf.Bellman_Ford_Algorithm();
	    
	    
	}
	
	

}
