package org.dsa.bst;

public class BinarySearchTree {
	Node insertBST( Node root  , int data) {
		  Node node = new Node(data);
		  if(root==null) {
			  root=node;
			  return node;
		  }
		  Node temp = root;
		  Node r=temp;
		  while(temp!=null) {
			  r=temp;
			  if(data>temp.data) {
				  temp=temp.right;
			  }
			  else {
				  temp=temp.left;
			  }
		  }
		  
		  if(data>r.data) {
		      r.right=node;
		  }
		  else {
		  r.left=node;
		  }
		  return node;		  
	  }
	public void inOrder(Node root) {
		if(root==null) {
			return ;
		}
		inOrder(root.left);
		System.out.print(root.data+" ");
		inOrder(root.right);
		
	}
	
	int findMinEle(Node root) {
		if(root==null) {
			return -1;
		}	
		Node temp = root;
		while(temp.left!=null) {
			temp=temp.left;
		}
		return temp.data;
	}
	
	int findMaxEle(Node root) {
		if(root==null) {
			return -1;
		}
		Node temp = root;
		while(temp.right!=null) {
			temp=temp.right;
		}
		return temp.data;
	}
	
	public boolean checkBST(Node root,int l,int r) {
		if(root==null) {
			return true;
		}
		if(l<=root.data && r>=root.data) {
			 boolean x = checkBST(root.left, l, root.data);
			 boolean y = checkBST(root.right, root.data , r);
			 return x&y;
			 
		}
		return false;
	}
	


}
