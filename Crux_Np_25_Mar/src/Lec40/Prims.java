package Lec40;

import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

import Lec5.new1;

public class Prims {

	private HashMap<Integer, HashMap<Integer, Integer>> map;

	public Prims(int v) {
		map = new HashMap<Integer, HashMap<Integer, Integer>>();
		for (int i = 1; i <= v; i++) {
			map.put(i, new HashMap<>());
		}
	}

	public void AddEdge(int v1, int v2, int cost) {

		map.get(v1).put(v2, cost);
		map.get(v2).put(v1, cost);

	}

	public int Prims() {
		PriorityQueue<PrimsPair> pq= new PriorityQueue<Prims.PrimsPair>((a,b)->a.cost-b.cost);
		HashSet<Integer>visited= new HashSet<Integer>();
		int sum =0;
		pq.add(new PrimsPair(1,1, 0));
		while (!pq.isEmpty()) {
			PrimsPair rp= pq.poll();
			if (visited.contains(rp.vtx)) {
				continue;
			}
			
			visited.add(rp.vtx);
			System.out.println(rp);
			sum= sum+rp.cost;
			for (int nbrs : map.get(rp.vtx).keySet()) {
				int cost= map.get(rp.vtx).get(nbrs);
				pq.add(new PrimsPair(nbrs, rp.vtx, cost));
			}
		}
		
		return sum;
	}
	class PrimsPair {
		int vtx;
		int aqvts;
		int cost;
		public PrimsPair(int vtx,int aqvts,int cost){
			this.vtx= vtx;
			this.aqvts= aqvts;
			this.cost= cost;
		}
		
		@Override
		public String toString() {
			return vtx+" "+aqvts+" "+cost;
		}
	}
	
	public static void main(String[] args) {
		Prims pq = new Prims(7);
		pq.AddEdge(1, 2, 5);
		pq.AddEdge(1, 4, 2);
		pq.AddEdge(3, 2, 3);
		pq.AddEdge(3, 4, 1);
		pq.AddEdge(5, 4, 6);
		pq.AddEdge(5, 6, 2);
		pq.AddEdge(5, 7, 4);
		pq.AddEdge(7, 6, 8);
		System.out.println(pq.Prims());
	}
}
