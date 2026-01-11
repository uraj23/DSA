package org.dsa.backtracking;

import java.util.ArrayList;
import java.util.List;

public class GenrateParathesis {
	public static void main(String[] args) {
		int  n = 3;
		parathesis(n);
	}
	public static void parathesis(int n) {
		List<String> list = new ArrayList<String>();
		genrate(n,0,0,"",list);
		System.out.println(list);
	}
     public static void genrate(int n, int op, int co, String temp, List<String> list) {
    	 if(temp.length()==n*2) {
    		 list.add(temp);
    		 return ;
    	 }
    	 
    	 if(op<n) {
    		 genrate(n, op+1, co, temp+"(", list);
    	 }
    	 
    	 if(op>co) {
    		 genrate(n, op, co+1, temp+")", list);
    	 }
    	 
		
	}

}
