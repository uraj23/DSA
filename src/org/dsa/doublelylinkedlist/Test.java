package org.dsa.doublelylinkedlist;
public class Test {
	public static void main(String[] args) {
		DLL dll = new DLL();
		dll.add(10);
		dll.add(20);
		dll.add(30);
		dll.add(40);
		dll.add(50);	
		dll.add(2, 45);
//		dll.removeAtBegin();
		dll.removeAtEnd();
	
		System.out.println(dll);
		System.out.println(dll.trverseReverseDir());		
	}

}
