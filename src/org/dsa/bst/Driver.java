package org.dsa.bst;

public class Driver {
	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree();
		Node node = new Node(1);
		bst.insertBST(node, 2);
		bst.insertBST(node,3);
		bst.insertBST(node,5);
		bst.insertBST(node ,6);
		bst.insertBST(node ,-1);
		bst.inOrder(node);
		System.out.println();
		System.out.println(bst.checkBST(node, Integer.MIN_VALUE, Integer.MAX_VALUE));
	}

}
