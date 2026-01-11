package org.dsa.stack;

public class Stack {
	int arr[];
	int top;
	int capacity;

	public Stack(int size) {
		arr = new int[size];
		top = -1;
		capacity = size;
	}

	public void push(int data) {
		if (isFull()) {
			System.out.println("Stack OVERFLOW ERROR");
			return;
		}
		arr[++top] = data;
		System.out.println("Element added to Stack " + data);
	}

	public void pop() {
		if (isEmpty()) {
			System.out.println("Stack is Empty");
			return;
		}
		System.out.println("Elemet is Removed from the Stack " + arr[top--]);

	}

	public boolean isFull() {
		return top == capacity - 1;
	}

	public boolean isEmpty() {
		return top == -1;
	}

	public void display() {
		if (isEmpty()) {
			System.out.println("Stack is Empty");
			return;
		}
		System.out.print("[");
		for (int i = 0; i <= top; i++) {
			System.out.print(i == 0 ? arr[i] : ", " + arr[i]);
		}
		System.out.println("]");
	}

	public int peek() {
		if (isEmpty()) {
			System.out.println("Stack is Empty");
			return -1;
		}
		return arr[top];
	}

}
