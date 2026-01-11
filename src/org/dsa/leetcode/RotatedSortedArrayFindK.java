package org.dsa.leetcode;

public class RotatedSortedArrayFindK {
	//Input: nums = [4,5,6,7,0,1,2], target = 3
	
	public static void main(String[] args) {
		int a[] = {4,5,6,7,0,1,2,3};
		int k=3;
     System.out.println(searchEleInRotated(a, a.length, k));
	}
	static int searchEleInRotated(int a[], int n, int k) {
		int l=0,r=n-1;
		
		while(l<=r) {
			int mid=(l+r)/2;
			if(a[mid]==k) {
				return mid;
			}
			else if(a[0]<=a[mid]) {
				if(a[0]<=k && k<=a[mid]) {
					r=mid-1;
				}
				else {
					l=mid+1;
				}
			}
			else {
				if(k>=a[mid] && k<=a[n-1]) {
					l=mid+1;
				}
				else {
					r=mid-1;
				}
			}
		}	
		return -1;		
		
	}

}
