package org.dsa.programs;

import java.util.PriorityQueue;
import java.util.Queue;

//Any number that should contains 1 or 2 or 3 not any another number

public class NthNumber123 {

	public static void main(String[] args) {
		
		
		
		Queue< Integer> pq = new PriorityQueue<Integer>();
		pq.add(1);
		pq.add(2);
		pq.add(3);
		int n=30;
		while(n>0) {
			int st = pq.poll();
			pq.add(st*10+1);
			pq.add(st*10+2);
			pq.add(st*10+3);
			System.out.print(st+",");
			n=n-3;
		}
		System.out.println();
		System.out.println(pq.size());
		
		
		
		
//	     Scanner sc = new Scanner(System.in);
//	     System.out.println("Enter start number ");
//	     int s = sc.nextInt();
//	     System.out.println("Enter end value");
//	     int e = sc.nextInt();
//	     
//	     for(int i=s;i<=e;i++)
//	    	 if(check(i)) {
//	    		 System.out.println(i);
//	    	 }
//	     
//	     sc.close();
	}

	public static boolean check(int n) {
		int last =0;
		while(n!=0) {
			last=n%10;
			if(!(last==1 || last==2 || last==3)) {
				return false;
			}
			n= n/10;
		}
		return true;
	}
}
