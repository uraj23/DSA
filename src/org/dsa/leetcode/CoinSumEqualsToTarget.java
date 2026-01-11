package org.dsa.leetcode;

public class CoinSumEqualsToTarget {

	public static void findTargets(int[] coin, int t, int sum, String s, int i) {
		if (sum == t) {
			System.out.println(s);
			return;
		}
		if (sum > t) {
			return;
		}
		if(i>coin.length-1) {
			return;
		}
		findTargets(coin, t, sum + coin[i], s + coin[i], i);
		
		findTargets(coin, t, sum, s, i+1);

	}
	public static void main(String[] args) {
		int coin[] = { 1, 3, 4 };
		findTargets(coin, 12, 0, "", 0);
	}

}
