package org.dsa.leetcode;

/*
 * Given arr positive integers , find maximum k , such that there is no sub-array of length k
 * with (sum>B)
 */
public class FindSuArrLengthK {
	public static void main(String[] args) {
		int a[] = {3,2,5,4,6,3,7,2};
		int B = 20;
		
		System.out.println(approxFindK(a, a.length, B));
	}
	static int approxFindK(int a[] ,int n,int B) {
		int l=1,r=n,ans=0;
		
		while(l<=r) {
			int mid =(l+r)/2;
			if(check(a,mid,B)) {
				ans=mid;
				l=mid+1;
			}
			else {
				r=mid-1;
			}
		}
		
		
		
		return ans;
	}
	
	static boolean check(int a[],int k , int B) {
		int sum=0;
		//find sum of first window sum of arr elements
		for(int i=0;i<k;i++) {
			sum=sum+a[i];
		}
		
		if(sum>B) {
			return false;
		}
		for(int i=k;i<a.length;i++) {
			sum=sum+a[i]-a[i-k];
			if(sum>B) {
				return false;
			}
		}
		return true;
	}
	

}
