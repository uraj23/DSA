package org.dsa.bst;

public class Node {
	Node left;
	Node right;
	int data;
	public Node(int data) {
		this.data =data;
	}
	@Override
	public String toString() {
		return ""+ data;
	}

	

}
