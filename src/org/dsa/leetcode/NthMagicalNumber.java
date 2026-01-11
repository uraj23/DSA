package org.dsa.leetcode;

/*
 * Find Nth magical number , Given A and B
 *   Nth multiples of a or b
 *   a=2 , b=3 and N=5
 *   output :- 2 3 4 6 8
 *   final output is 8
 *   using binary search we can apply
 *   starting multiples of a and b is min(a,b)
 *   ending multiple of Nth value is min(a,b)*n 
 *    In this range our ans lies 
 *    count of multiples a,b = X/a + X/b  - X/a*b;
 *    is equals to n print it
 */
public class NthMagicalNumber {
	public static void main(String[] args) {
		int a=5,b=7,N=3;
		System.out.println(findNthMagicalNumber(a,b,N));
	}

	public static int findNthMagicalNumber(int a, int b, int N) {

		int l=Integer.min(a, b);
		int r=Integer.min(a,b)*N;
		while(l<=r) {
			int mid =(l+r)/2;
			int mul=(mid/a)+(mid/b)-(mid/(a*b));
			if(mul==N) {
				return mid;
			}
			else if(mul<N) {
				l=mid+1;
			}
			else {
				r=mid-1;
			}	
		}		
		return -1;
	}

}
