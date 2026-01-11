package org.dsa.tree;

public class Pair {
	Node node;
	int lev;
	public Pair(Node node, int data) {
		this.node = node;
		this.lev = data;
	}
	@Override
	public String toString() {
		return "Pair [node=" + node + ", lev=" + lev + "]";
	}
	
	

}
