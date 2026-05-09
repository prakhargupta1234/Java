package LinkedList;

import com.sun.org.apache.bcel.internal.generic.RET;

import LinkedList.AddTwoNumbers.ListNode;

public class Convert_Binary_Number_ina_LinkedList_to_Integer {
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
	    public int getDecimalValue(ListNode head) {
	    	String ans="";
	        ListNode node = head;
	        while (node!=null) {
				ans= ans+node.val;
				node= node.next;
			}
	        
	        int n=ans.length();
	        int sum=0;
	        int pos=0;
	        while (n>0) {
				if (ans.charAt(n-1)=='1') {
					sum=sum+(1<<pos);
				}
				pos++;
	        	n--;
			}
	        
	        return sum;
	    }
	    
	    
	    
	}

}
