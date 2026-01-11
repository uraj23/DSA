package org.dsa.backtracking;

import java.util.ArrayList;
import java.util.List;

public class PermutationsOnString {
	
	public static void main(String[] args) {
		
		String s = "abcd";
		System.out.println(permute(s));
	}
	public static List<String> permute(String s){
		List<String> list = new ArrayList<String>();
		
		genrateAll(s,"",list);
		return list;
		
	}
	private static  void genrateAll(String s, String temp, List<String> list) {
		if(s.length()==0) {
			list.add(temp);
			return;
		}		
		for(int i=0;i<s.length();i++) {
			genrateAll(s.substring(0,i)+s.substring(i+1), temp+s.charAt(i), list);
		}		
	}

}
