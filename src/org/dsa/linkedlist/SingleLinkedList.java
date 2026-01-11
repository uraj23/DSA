package org.dsa.linkedlist;

public class SingleLinkedList {
	Node head;
	Node tail;
	int size;

	public SingleLinkedList() {
	}

	public void add(int data) {
		Node node = new Node(data);
		if (head == null) {
			head = node;
			tail = node;
		} else {
			tail.next = node;
			tail = node;
		}
		size++;
	}

	public void print() {
		if(head==null) {
			System.out.println("[]");
			return;
		}
		StringBuilder sb = new StringBuilder();
		Node curr = head;
		sb.append("[");
		while (curr.next != null) {
			sb.append(curr.data + " ,");
			curr = curr.next;
		}
			sb.append(curr.data + "]");
		System.out.println(sb);
	}

	public void addFirst(int data) {
		Node node = new Node(data);
		if (head == null) {
			head = node;
			return;
		}
		Node curr = head;
		head = node;
		head.next = curr;
		size++;
	}

	public void addLast(int data) {
		add(data);
	}

	public void insert(int position, int data) {
		if (position < 1 || position > size + 1) {
			throw new RuntimeException("Invalid position is " + position);
		} else if (position == 1) {
			addFirst(data);
		} else if (position == size + 1) {
			add(data);
		} else {
			Node curr = head;
			while (position - 1 > 1) {
				curr = curr.next;
				position--;
			}
			Node node = new Node(data);
			node.next = curr.next;
			curr.next = node;
			size++;
		}
	}

	public boolean isEmpty() {
		return head == null;
	}

	public int size() {
		return size;
	}

	public int deleteAtBegining() {
		if (head == null) {
			throw new RuntimeException("Head is null you can't remove Elemet ");
		}
		int temp = head.data;
		Node curr = head.next;
		head.next = null;
		head = curr;
		return temp;
	}

	public int deleteAtEndining() {
		if (head == null) {
			throw new RuntimeException("Head is null you can't remove Elemet ");
		} else if (head.next == null) {
			int val = head.data;
			head = null;
			tail = null;
			return val;
		}
		int pos = 1;
		Node curr = head;
		while (pos < size - 2) {
			curr = curr.next;
			pos++;
		}
		tail = curr;
		int val = tail.next.data;
		tail.next = null;
		return val;

		/*
		 * while(curr.next.next!=null) { curr=curr.next; pos++; } int val =
		 * curr.next.data; tail=curr; tail.next=null; return val;
		 * 
		 */
	}

	public int delete(int position) {

		if (head == null || position<1 || position>size ) {
			throw new NoSuchElementFoundException("List is Empty, you can't remove Ele");
		} else if (position == 1) {
			Node curr = head;
			head = head.next;
			curr.next = null;
			return curr.data;
		}
		else {
			Node curr=head;
			while(position>2) {
				curr=curr.next;
				position--;				
			}
			int val = curr.next.data;
			Node temp=curr.next.next;
			curr.next.next=null;
			curr.next=temp;
			return val;
		}
	}
	Node getHeadNode() {
		return head;
	}
	public void print(Node node) {
		while(node!=null) {
			System.out.println(node.data);
			node =node.next;
		}
	}
	
   public void remove(int ele) {
	   if(head==null) {
		   throw new NoSuchElementFoundException("List is Empty, you can't remove Ele");
	   }
	   if(head.data==ele) {
		   head=head.next;
		   return ;
	   }
	   Node temp = head;
	   while(temp.next!=null) {
		   if(temp.next.data==ele) {
			   temp.next=temp.next.next;
			   System.out.println("Element removed Succesfully!");
			   return ;
		   }
		   temp = temp.next;
	   }
   }
}
