package org.dsa.backtracking;

import java.util.Arrays;
public class Permutations {
	public static void main(String[] args) {

		int a[] = { 1, 2, 3,4}; 
		int temp[] = { -1, -1, -1 ,-1};
		genrate(0, a.length, a, temp);
	}

	
	public static void genrate(int ind ,int n,int a[] ,int[] temp) {
		
		if(ind==n) {
			System.out.println(Arrays.toString(temp));
			return ;
		}
		
		for(int j=0;j<n;j++) {
			if(temp[j]==-1) {
				temp[j]=a[ind];
				genrate(ind+1, n, a, temp);
				temp[j]=-1;
			}
		}
	}
}






















	
//	public static void generatePermutations(int ind, int n, int a[], int[] temp) {
//		if (ind == n) {
//			System.out.println(Arrays.toString(temp));
//			return;
//		}
//		for (int j = 0; j < n; j++) {
//			if (temp[j] == -1) {
//				temp[j] = a[ind];
//				generatePermutations(ind + 1, n, a, temp);
//
//				temp[j] = -1;
//			}
//
//		}
//	}
//
//}
