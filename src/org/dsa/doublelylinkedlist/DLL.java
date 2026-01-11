package org.dsa.doublelylinkedlist;

public class DLL {
	Node head;
	Node tail;
	public void add(int data) {
		Node node = new Node(data);
		if (head == null) {
			head = node;
			tail = node;
		} else {
			tail.next = node;
			node.prev = tail;
			tail = node;
		}
	}

	public String toString() {
		StringBuilder sb = new StringBuilder("");
		sb.append("[");
		Node temp = head;
		while (temp.next != null) {
			sb.append(temp.data + ", ");
			temp = temp.next;
		}
		sb.append(temp.data + "]");
		return sb.toString();
	}

	public String trverseReverseDir() {
		StringBuilder sb = new StringBuilder("[");
		Node temp = tail;
		while (temp.prev != null) {
			sb.append(temp.data + " ,");
			temp = temp.prev;
		}
		sb.append(temp.data + "]");
		return sb.toString();
	}

	public void add(int ind, int ele) {
		if (ind < 0 || ind >= size()) {
          throw new InvalidIndexExeception("Invalid index , you can't insert Node");
          }
		Node temp = head;
		while(ind>1) {
			temp=temp.next;
			ind--;
		}
		Node node = new Node(ele);
		Node copyNext = temp.next;
		temp.next=node;
		node.prev=temp;
		node.next=copyNext;
		copyNext.prev=node;		
	}

	public int size() {
		int c = 0;
		Node temp = head;
		while (temp != null) {
			temp = temp.next;
			c++;
		}
		return c;
	}
	
	public void removeAtBegin() {
		if(head==null) {
			throw new EmptyException("Doubley linked list is Empty, you can't remove Node at begining");
		}
		
		head=head.next;
		head.prev=null;
		
	}
	
	public void removeAtEnd() {
		if(head==null) {
			throw new EmptyException("Doubley linked list is Empty, you can't remove Node at Ending");
		}
		tail=tail.prev;
		tail.next=null;
	}
	
	

}
