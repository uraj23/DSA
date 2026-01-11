package org.dsa.backtracking;

import java.util.Arrays;
import java.util.Stack;

public class GenerateAllSubSets {

	public static void allSubsets(int ind, int arr[], Stack<Integer> st) {
		if (ind >= arr.length) {
			System.out.println(st);
			return;
		}

		allSubsets(ind + 1, arr, st);
		st.push(arr[ind]);
		allSubsets(ind + 1, arr, st);
		st.pop();

	}

	public static void main(String[] args) {
		int a[] = { 7, 3, 6 };
		Arrays.sort(a);
		allSubsets(0, a, new Stack<Integer>());
	}

}
