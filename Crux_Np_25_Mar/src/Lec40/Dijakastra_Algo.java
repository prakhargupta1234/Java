package Lec40;

import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

import Lec40.Prims.PrimsPair;

public class Dijakastra_Algo {

	private HashMap<Integer , HashMap<Integer, Integer>> map;

	public Dijakastra_Algo(int v) {
		map = new HashMap<>();
		for (int i = 1; i <= v; i++) {
			map.put(i, new HashMap<>());

		}
	}

	public void AddEdge(int v1, int v2, int cost) {
		map.get(v1).put(v2, cost);
		map.get(v2).put(v1, cost);
	}
	
	
	class DijakastraPair {
		int vtx;
		String aqvts;
		int cost;
		public DijakastraPair(int vtx,String aqvts,int cost){
			this.vtx= vtx;
			this.aqvts= aqvts;
			this.cost= cost;
		}
		
		@Override
		public String toString() {
			return vtx+" "+aqvts+" @ "+cost;
		}
	}
	
	public void Dijakastra(int src) {
		PriorityQueue<DijakastraPair> pq = new PriorityQueue<>((a, b) -> a.cost - b.cost);
		HashSet<Integer> visited= new HashSet<Integer>();
		pq.add(new DijakastraPair(src, ""+src, 0));
		while (!pq.isEmpty()) {
			//1.remove
			DijakastraPair rp=pq.poll();
			//2.ignore
			if (visited.contains(rp.vtx)) {
				continue;
			}
			//3.marked visited
			visited.add(rp.vtx);
			
			//4.self work
			System.out.println(rp);
			//5.Add unvisited neighbour
			for (int nbrs : map.get(rp.vtx).keySet()) {
				if (!visited.contains(nbrs)) {
					int cost = map.get(rp.vtx).get(nbrs);
					pq.add(new DijakastraPair(nbrs, rp.aqvts+nbrs, rp.cost+cost));
				}
			}
			
		}
	}
	
	public static void main(String[] args) {
		Dijakastra_Algo dj = new  Dijakastra_Algo(7);
		dj.AddEdge(1, 2, 2);
		dj.AddEdge(2, 3, 3);
		dj.AddEdge(1, 4, 10);
		dj.AddEdge(4, 5, 8);
		dj.AddEdge(3, 4, 1);
		dj.AddEdge(5, 6, 5);
		dj.AddEdge(5, 7, 6);
		dj.AddEdge(6, 7, 4);
		dj.Dijakastra(1);
	}
}
