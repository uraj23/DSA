package org.dsa.stack;

public class StackImpl {
	Node head;
	Node tail;
	int size;
	
	public void push(int data) {
		Node node = new Node(data);
		if(head==null) {
			head=node;
			tail=node;
		}
		else {
			tail.next=node;
			node.prev=tail;
			tail=node;
		}
		size++;
	}
	
	public int pop() {
		int temp = tail.data;
		tail=tail.prev;
		tail.next=null;
		return temp;
	}
	public int size() {
		return size;
	}
	public boolean isEmpty() {
		return head==null;
	}
	
	@Override
	public String toString() {
		if(head==null) {
			return "[]";
		}
		String res="[";
		Node temp=head;
		while(temp.next!=null) {
			res=res+temp.data+" ,";
			temp = temp.next;
		}
		res = res+temp.data+"]";
		return res;	
	}
	

}
