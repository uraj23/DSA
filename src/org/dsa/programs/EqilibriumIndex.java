package org.dsa.programs;

public class EqilibriumIndex {
	public static void main(String[] args) {
		int [] arr = {-7, 1, 5, 2, -4, 3};
		int n = arr.length;
		int ts=0;
		for(int i=0;i<n;i++) {
			ts+=arr[i];
		}
		int ls=0;
		for(int i=0;i<n;i++) {
			int rs = ts-ls-arr[i];
			if(rs==ls) {
				System.out.println(i);
			}
			ls=ls+arr[i];
		}
	}

}
