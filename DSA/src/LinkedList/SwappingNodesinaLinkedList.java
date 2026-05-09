package LinkedList;

import java.util.List;

import Stack_Assignment.Linked_List_K_Append.ListNode;

public class SwappingNodesinaLinkedList {

	class ListNode {
		int val;
		ListNode next;

		ListNode(int val) {
			this.val = val;
			this.next = null;
		}
	}
	class Solution {
	    public ListNode swapNodes(ListNode head, int k) {
	    	
	    	//optimized solution
//	        ListNode start= head;
//	        for (int i = 0; i < k; i++) {
//				start= start.next;
//			}
//	        
//	        ListNode f1= start;
//	        
//	        ListNode slow= head;
//	        while (start.next!=null) {
//				start= start.next;
//				slow= slow.next;
//			}
//	        
//	        int temp= f1.val;
//	        f1.val= slow.val;
//	        slow.val= temp;
//	        
//	        return head;
	    	
	    	//another approach
	    	int length=0;
	    	ListNode node= head;
	    	while (node!=null) {
				length++;
				node= node.next;
			}
	    	
	    	
	    	ListNode slow= head;
	    	ListNode fast= head;
	    	
	    	
	    	for (int i = 1; i < k; i++) {
				slow= slow.next;
			}
	    	
	    	for (int i = 1; i < length-k+1; i++) {
				fast= fast.next;
			}
	    	
	    	int temp = slow.val;
	    	slow.val= fast.val;
	    	fast.val= temp;
	    	
	    	return head;
	    }
	}

}
