package LinkedList;

import LinkedList.AddTwoNumbers.ListNode;

public class Remove_Nth_Node_From {

	public class ListNode {
		int val;
		ListNode next;

		ListNode() {
		}

		ListNode(int val) {
			this.val = val;
		}

		ListNode(int val, ListNode next) {
			this.val = val;
			this.next = next;
		}
	}
	
	
	class Solution {
//	    public ListNode removeNthFromEnd(ListNode head, int n) {
//	    	int length=0;
//	    	ListNode node = head;
//	    	while (node!=null) {
//	    		length++;
//				node= node.next;
//			}
//	    	
//	    	if (n== length) {
//				head= head.next;
//			}
//	    	int nth= length-n;
//	    	node= head;
//	    	for (int i = 1; i < nth; i++) {
//				node = node.next;
//				
//	    	}
//	    	node.next= node.next.next;
//	    	
//	    	return head;
//	    }
		
	    public ListNode removeNthFromEnd(ListNode head, int n) {
	    	ListNode fast= head;
	    	for (int i = 0; i < n; i++) {
				fast = fast.next;
			}
	    	
	    	if ( fast==null) {
				return head.next;
			}
	    	
	    	ListNode slow= head;
	    	while (fast.next!= null) {
	    		slow = slow.next;
	    		fast= fast.next;
				
			}
	    	
	    	slow.next= slow.next.next;
	    	
	    	return head;
	    	
	    	
	    }
	}

}
