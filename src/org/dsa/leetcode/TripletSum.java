package org.dsa.leetcode;

//Given sorted array count triplet sum
// arr[i]+arr[j]+arr[k]==sum or (a+b+c=sum)

public class TripletSum {
	public static void main(String[] args) {
		int arr[] = { -8, -4, -3, -1, 2, 3, 5, 7, 9 };
		int sum = 14;
		int n = arr.length;
		for (int i = 0; i < n; i++) {
//			int a=arr[i];
			int j = i + 1, k = n - 1;
			while (j < k) {
				if (arr[j] + arr[k] == sum - arr[i]) {
					System.out.println(arr[i] + " " + arr[j] + " " + arr[k] + " = " + sum);
					j++;
					k--;
				} else if (arr[j] + arr[k] > sum - arr[i] && arr[k] > arr[j]) {
					k--;
				} else {
					j++;
				}
			}
		}

	}

}
