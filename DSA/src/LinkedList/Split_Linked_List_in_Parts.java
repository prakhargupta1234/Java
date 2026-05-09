package LinkedList;

import LinkedList.Odd_Even_Linked_List.ListNode;

public class Split_Linked_List_in_Parts {

	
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
	    public ListNode[] splitListToParts(ListNode head, int k) {
	        ListNode[] ans= new ListNode[k];
	        
	        ListNode node = head;
	        int size = 0;
	        while (node!=null) {
				size++;
				node = node.next;
			}
	        
	        node= head;
	         int length= size/k;
	         int extra = size%k;
	         ListNode prev= null;
	        for (int i = 0; i <k; i++) {
				if (node==null) {
					break;
				}
				
				ans[i]= node;
				
				for (int j = 0; j < length; j++) {
					prev = node;
					node = node.next;
				}
				
				if (extra>0) {
					prev = node;
					node = node.next;
					extra-=1;
				}
				
				prev.next=null;
			}
	        return ans;
	    }
	}
}
