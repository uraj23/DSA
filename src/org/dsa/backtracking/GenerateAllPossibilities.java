package org.dsa.backtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
public class GenerateAllPossibilities {
	static List<Stack<Integer>> ls = new ArrayList<Stack<Integer>>();
	static Stack<Integer> st = new Stack<Integer>();

	public static void generate(int ind, int n) {

		if (ind == n) {
			ls.add((Stack<Integer>) st.clone());
			return;
		}

		st.push(0);
		generate(ind + 1, n);
		st.pop();
		st.push(1);
		generate(ind + 1, n);
		st.pop();
	}

	public static void main(String[] args) {

		generate(0, 3);
		System.out.println(ls);
	}

}
