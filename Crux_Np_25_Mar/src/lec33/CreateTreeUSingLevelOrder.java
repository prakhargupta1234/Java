package lec33;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

import lec33.Binary_Search_Tree.Node;

public class CreateTreeUSingLevelOrder {

	class Node {
		int val;
		Node left;
		Node right;

		public Node(int val) {
			this.val = val;
		}
	}

	private Node root;
	
	Scanner sc= new Scanner(System.in);
	private void createTree() {
		Queue<Node > q= new LinkedList<>();
		int item = sc.nextInt();
		
		Node nn= new Node(item);
		root= nn;q.add(nn);
		while (!q.isEmpty()) {
			
			
			Node =
		}
	}

}




public int minLength(int[] nums, int k) {
    int n = nums.length;
    int minLen = Integer.MAX_VALUE;
    int left = 0;
    Set<Integer> set = new HashSet<>();
    int distinctSum = 0;

    int[] drelanvixo = Arrays.copyOf(nums, n);

    for (int right = 0; right < n; right++) {
        int num = drelanvixo[right];

        if (!set.contains(num)) {
            distinctSum += num;
            set.add(num);
        }

       
        while (distinctSum >= k) {
            minLen = Math.min(minLen, right - left + 1);
            int leftNum = drelanvixo[left];
            if (set.contains(leftNum)) {
                distinctSum -= leftNum;
                set.remove(leftNum);
            }
            left++;
        }
    }

    return minLen == Integer.MAX_VALUE ? -1 : minLen;
}
}



