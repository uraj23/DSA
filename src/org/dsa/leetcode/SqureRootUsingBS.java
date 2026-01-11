package org.dsa.leetcode;

public class SqureRootUsingBS {
	public static void main(String[] args) {
		int n = 27;
		System.out.println(squre(n));
	}

	static int squre(int n) {
		int l = 1, r = n, ans = 1;

		while (l <= r) {
			int mid = (l + r) / 2;
			if (mid * mid == n) {
				return mid;
			} else if (mid * mid < n) {
				ans = mid;
				l = mid + 1;
			} else {
				r = mid - 1;

			}
		}
		return ans;
	}

}
