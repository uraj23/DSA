package org.dsa.tree;

public class Node {
	Node left;
	int data;
	Node right;
	public Node(int data){
		this.data=data;
		left=right=null;
	}
	@Override
	public String toString() {
		return ""+data ;
	}
	
	

}
