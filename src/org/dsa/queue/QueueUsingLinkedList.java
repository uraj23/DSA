package org.dsa.queue;

public class QueueUsingLinkedList {
	static class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	static class Queue {
		static Node head = null;
		static Node tail = null;

		public static boolean isEmpty() {
			return head == null && tail == null;
		}

		public static void add(int data) {
			Node node = new Node(data);
			if (head == null) {
				head = tail = node;
				return;
			}
			tail.next = node;
			tail = node;
		}

		public static int remove() {
			if (isEmpty()) {
				System.out.println("Queue is Empty");
				return -1;
			}
			int fornt = head.data;
			if (tail == head) {
				tail = head = null;
			} else {
				head = head.next;
			}
			return fornt;
		}
		
		public static void print() {
			Node curr = head;
			while(curr!=null) {
				System.out.print(curr.data+" ");
				curr=curr.next;
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
         Queue q = new Queue();
         q.add(1);
         q.add(2);
         q.add(3);
         q.add(4);
         q.add(14);
         q.add(4);
         q.add(45);
         q.remove();
         q.remove();
         q.remove();
         q.print();
         
	}

}
