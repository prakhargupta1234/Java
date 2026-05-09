package LinkedList;



public class DeletetheMiddleNodeofaLinkedList {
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

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	}
	
	
	 public static ListNode DeleteMiddle(ListNode head) {
	        ListNode mid= middleNode(head);
	        if(mid.val==0) {
				return removeFirst();
			}
			else if(mid.val==size-1) {
				return removelast();
			}
			else {
				ListNode prev=geNode(mid.val-1);
				ListNode curr=prev.next;
				prev.next=curr.next;
				curr.next=null;
				size--;
				return curr;
			}
	    }
	 public static ListNode middleNode(ListNode head) {
	        
	        ListNode fast =head;
	        ListNode slow=head;
	        while(fast!=null&& fast.next!=null){
	            fast = fast.next.next;
	            slow = slow.next;
	        }
	        return slow;

	    }
}
