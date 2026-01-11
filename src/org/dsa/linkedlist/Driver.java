package org.dsa.linkedlist;

public class Driver {
	public static void main(String[] args) {
		SingleLinkedList sl = new SingleLinkedList();
		sl.add(20);
		sl.add(30);
		sl.add(40);
		sl.add(50);
		sl.add(70);
		sl.add(80);
//		System.out.println(sl.delete(1));
//		System.out.println(sl.delete(1));
//		System.out.println(sl.delete(1));
//		System.out.println(sl.delete(1));
//		System.out.println(sl.delete(1));
//		sl.delete(1);
//		sl.print();
//		Node headNode = sl.getHeadNode();
//		sl.print(headNode);	
//		sl.print();
//		sl.add(200);
//		sl.print(headNode);
//		sl.delete(29);
		
		sl.remove(20);		
		sl.print();
		
		}
}
