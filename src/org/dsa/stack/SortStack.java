package org.dsa.stack;

import java.util.Stack;

//Sort the stack and your allowed to use one more stack
//to sort ascending order stack
public class SortStack { 
	public static void main(String[] args) {
		Stack<Integer> s1 = new Stack<Integer>();
		s1.push(-5);
		s1.push(-1);
		s1.push(4);
		s1.push(3);
		s1.push(-3);
		s1.push(3);
		s1.push(30);
		s1.push(25);
		Stack<Integer> s2 = new Stack<Integer>();
		s2.push(s1.pop());
		while(!s1.isEmpty()) {
			int x = s1.peek();
			        s1.pop();
			while( !s2.isEmpty() &&  x<s2.peek()) {
				s1.push(s2.pop());				
			}
			s2.push(x);
		}
		System.out.println(s2);
		//T.C = 0(n^2)
		//S.C = 0(n) 
	}
}
