package org.dsa.tries;

public class Test {
	public static void main(String[] args) {
		TreeNode root = new TreeNode(' ');
		
		Tries tri = new Tries();
		tri.insert(root, "hello");	
        tri.insert(root, "yuvaraj");
        tri.insert(root, "hellos");
        tri.insert(root, "yuva");
		tri.insert(root, "raj");
		tri.printAllWords(root);

		
	}

}
