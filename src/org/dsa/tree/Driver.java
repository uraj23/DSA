package org.dsa.tree;

public class Driver {
	public static void main(String[] args) {
		Node root = new Node(3);
		root.left = new Node(7);
		root.right = new Node(9);
		root.left.left = new Node(8);
		root.right.left = new Node(6);
		root.right.left.left = new Node(18);
		root.right.left.right = new Node(14);
		root.right.left.left.left = new Node(33);
		root.right.left.left.right = new Node(12);
		root.right.left.left.left.left = new Node(41);
		root.right.left.left.right.left = new Node(19);
		root.right.left.left.right.left.left = new Node(17);
		root.right.right = new Node(4);
		root.right.right.right = new Node(-9);
		root.right.left.right = new Node(14);
		root.right.left.right.left = new Node(25);
		root.right.left.right.left.left = new Node(24);
		BinaryTree bt = new BinaryTree();
		
		
		System.out.println(bt.search(root, 33));
		
		
		//lowest common anscestors for two nodes find out 
		//but two node should present ( check base condition if node not present)
		//otherwise null pointer Exception will get
		System.out.println(bt.LCA(root, 41, 17));
		

		//Two node data should be present then we can find the path of two Nodes{8 to -9}[8,7,3,9,4,-9]
		System.out.println(bt.findPathBetweenTwoNode(root, 8, -9));
//		List<Integer> list = new ArrayList<Integer>();
//	        bt.getPath(root,list , 17);//but this will gives reversed order path 
//	        System.out.println(list);

//		BinarySearchTree bst = new BinarySearchTree();
//		System.out.println(bst.checkBST(root, Integer.MIN_VALUE,Integer.MAX_VALUE));
		
		System.out.println(bt.maxPath(root));
	}
}
