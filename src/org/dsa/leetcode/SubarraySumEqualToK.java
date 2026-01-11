package org.dsa.leetcode;

import java.util.Arrays;

/*
 * Given array ele +ve , find count subarray sum with sum==k
 */
public class SubarraySumEqualToK {
	
	public static void main(String[] args) {
		int a[]= {3,2,5,0,1,8,6,2,10};
		subarrSum(a, a.length, 0);
	}
	public static int subarrSum(int a[] ,int n,int k) {
		//int pf [] = new int[n];
		for(int i=1;i<n;i++) {
			a[i]=a[i-1]+a[i];
		}
		System.out.println(Arrays.toString(a));
		return 0;
	}

}
