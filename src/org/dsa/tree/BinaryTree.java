package org.dsa.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

public class BinaryTree {	 
	 void inOrder(Node node) {
		 if(node!=null) {
			 inOrder(node.left);
			 System.out.println(node.data);
			 inOrder(node.right);
		 }
	 }
	 void preOrder(Node root) {
		 if(root==null) {
			 return ;
		 }
		 System.out.print(root.data+" ");
		 preOrder(root.left);
		 preOrder(root.right);
	 }
	 void postOrder(Node root) {
		 if(root==null) {
			 return ;
		 }
		 postOrder(root.left);
		 postOrder(root.right);
		 System.out.print(root.data+" ");
	 }
	  void levelOrder(Node root) {		  
		  if(root==null) {
			  return ;
		  }
		  
		  Queue<Node> q = new LinkedList<Node>();
		    q.add(root);
		    while(!q.isEmpty()) {
		    	Node temp = q.poll();
		    	System.out.print(temp.data+" ");
		    	if(temp.left!=null) {q.add(temp.left);}
		    	if(temp.right!=null) {q.add(temp.right);}
		    	
		    }
		  
	  }
	  
	  void printLevelByLevel(Node root) {
		  if(root==null) {
			  return ;
		  }
		  Queue<Node> q = new LinkedList<Node>();
		  q.add(root);
		  q.add(null);
		  while(q.size()>1) {
			  Node temp =q.poll();
			   if(temp==null) {
				  q.add(null);
				  System.out.println();
				  continue;
			  }
			   System.out.print(temp.data+" ");
			   if(temp.left!=null)q.add(temp.left);
			   if(temp.right!=null)q.add(temp.right);
		  }
		  
	  }
	  
	  void leftView(Node root) {
		  if(root==null) {
			  return;
		  }
		  
		  Queue<Node> q = new LinkedList<Node>();
		  q.add(root);
		  q.add(null);
		  Node prev=root;
		  System.out.print(root.data+" ");
		  while(q.size()>1) {
			  Node temp = q.poll();
			  
			  if(prev == null) {
				  System.out.print(temp.data+" ");
			  }
			  prev=temp;
			  if(temp==null) {
				  q.add(null);
				  continue;
			  }
			  if(temp.left!=null)q.add(temp.left);
			  if(temp.right!=null)q.add(temp.right);
		  }
	  }
	  
	  
	  void rightView(Node root) {
		  if(root==null) {
			  return ;
		  }
		  Queue<Node> q = new LinkedList<Node>();
		  q.add(root);
		  q.add(null);
		  Node prev = root;
		  while(q.size()>1) {
			  Node temp = q.poll();
			  
			  if(temp==null) {
				  System.out.print(prev.data+" ");
			  }
			  prev=temp;
			  
			  if(temp==null) {
				  q.add(null);
				  continue;
			  }
			  if(temp.left!=null)q.add(temp.left);
			  if(temp.right!=null) q.add(temp.right);
		  }
		  //last Node will store inside prev variable
		  System.out.println(prev.data);
	  }
	  
	  void verticalOrderTraversal(Node root) {
		  if(root==null) {
			  return ;
		  }		  
		  Map<Integer, List<Node>> tm = findingAllVertices(root);
		  System.out.println(tm);	  
	  }	 

	  void topView(Node root) {
		  if(root==null) {
			  return ;
		  }	  
		 Map<Integer, List<Node>> tm =findingAllVertices(root);
		  for( Map.Entry<Integer, List<Node>> entry : tm.entrySet()) {
 			    System.out.println(entry.getValue().get(0));			  
		  }	  
	  }
	  
	  public Map<Integer, List<Node>> findingAllVertices(Node root){
		  if(root==null) {
			  return null;
		  }		  
		  Queue<Pair> q = new LinkedList<>();
		  TreeMap<Integer, List<Node>> tm = new TreeMap<>();
		  q.add(new Pair(root,0));
		  while(!q.isEmpty()) {
			  Pair pair = q.poll();
			      Node node = pair.node;
			      int level = pair.lev;
			     if(tm.containsKey(level)) {
			    	 tm.get(level).add(node);
			     }       
			     else {
			    	 tm.put(level, new ArrayList<Node>());
			    	 tm.get(level).add(node);
			     }
			     if(node.left!=null) {
			    	 q.add(new Pair(node.left,level-1));
			     }
			     if(node.right!=null) {
			    	 q.add(new Pair(node.right,level+1));
			     }		  
	         }
		  return tm;
	  }
	  void bottomView(Node root) {
		  if(root==null) {
			  return ;
		  }		  
		  Map<Integer, List<Node>> tm = findingAllVertices(root);
		  for( Map.Entry<Integer, List<Node>> entry : tm.entrySet()) {
			  System.out.print(entry.getValue().getLast()+" ");
		  }
	  } 
	  
	  
	  public boolean getPath(Node root,List<Integer> path,int k){
		  if(root==null) {
			  return false;
		  }
		  if(root.data==k) {
			  path.add(root.data);
			  return true;
		  }
		  if(getPath(root.left,path,k)|| getPath(root.right, path, k)) {
			  path.add(root.data);
			  return true;
		  }
		  return false;
	  }
	  
	  
	  public List<Integer> findPathBetweenTwoNode(Node root , int n1 ,int n2) {
		  
		  List<Integer> path1 = new ArrayList<Integer>();
		  List<Integer> path2 = new ArrayList<Integer>();
		  
		        getPath(root, path1, n1);
		        getPath(root, path2, n2);
		        
		       path1= path1.reversed();
		       path2=path2.reversed();
		       
		       int i=0;
		       while(i<path1.size() && i<path2.size() && path1.get(i)==path2.get(i)) {
		    	   i++;
		       }
		       List<Integer> res = new ArrayList<Integer>();
		       for(int j=path1.size()-1;j>=i-1;j--) {
		    	   res.add(path1.get(j));
		       }
		       
		       for(int j=i;j<path2.size();j++) {
		    	   res.add(path2.get(j));
		       }	       
		        return res;
	  }
	  
	  //Lowest common ansesistors
	  public int LCA(Node root, int node1 , int node2) {
		  List<Integer> path1 = new ArrayList<Integer>();
		  List<Integer> path2 = new ArrayList<Integer>();
		  
		        getPath(root, path1, node1);
		        getPath(root, path2, node2);
		        
		        int i=path1.size()-1,j=path2.size()-1;
		        while(i>=0 && j>=0 && path1.get(i)==path2.get(j)) {
		        	i--;j--;
		        }
		        
		        return path1.get(i+1);	  
	  }
	  
	   public int maxPath(Node root) {
		   if(root==null) {
			   return 0;
		   }
		   
		   int left = maxPath(root.left);
		   int right = maxPath(root.right);
		   
		   return root.data+Math.max(0, Math.max(left, right));
	   }
	   
	   public boolean search(Node root , int k) {
		   
		   if(root==null) {
			   return false;
		   }
		   
		   if(root.data==k) {
			   return true;
		   }
		   
		    boolean ls = search(root.left , k);
		    boolean rs = false;
		   if(!ls) {
			   rs= search(root.right, k);
		   }
		   return ls||rs;
	   }
	  	  
	   
}
	  

