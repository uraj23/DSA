package org.dsa.stack;

public class PascalTriangle {
	public static void main(String[] args) {
		int r=6;
		for(int i=0;i<r;i++) {
			for(int j=1;j<=r-i;j++) {
				System.out.print(" ");
			}
			int num=1;
			for(int j=0;j<=i;j++) {
				System.out.print(num+" ");
				num=num*(i-j)/(j+1);
			}
			System.out.println();
		}
	}

}
