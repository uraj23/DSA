package org.dsa.stack;

public class Test {
	public static void main(String[] args) {
		StackImpl st = new StackImpl();
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		
		System.out.println(st.pop());
		System.out.println(st.size);
		System.out.println(st.isEmpty());
		System.out.println(st);
	}

}
