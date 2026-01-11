package org.dsa.queue;

public class QueueUsingArr {
	
	static class Queue{
		static int arr[];
		static int size;
		static int rear;
	
		Queue(int n){
			arr=new int[n];
			size=n;
			rear=-1;
		}
		
		public static boolean isEmpty() {
			return rear==-1;
		}
		//add function
		public static void add(int data) {
			if(rear==size-1) {
				System.out.println("queue is full");
				return;
			}
			rear=rear+1;
			arr[rear]=data;
		}
		
		//remove 
		public static int remove() {
			if(isEmpty()) {
				System.out.println("Queue if Empty");
				return -1;
			}
			int fornt=arr[0];
			for(int i=0;i<rear;i++) {
				arr[i]=arr[i+1];
			}
			rear=rear-1;
			return fornt;
		}
		//peek function
		public static int peek() {
			if(isEmpty()) {
				System.out.println("Queue is empty");
				return -1;
			}	
			return arr[0];
		}		
	}
	
	public static void main(String[] args) {
		Queue queue = new Queue(5);
		queue.add(1);
		queue.add(2);
		queue.add(3);
		queue.add(4);
		queue.add(5);
		
		while(!queue.isEmpty()) {
			System.out.println(queue.peek());
			queue.remove();
		}
		
	}
	

}
