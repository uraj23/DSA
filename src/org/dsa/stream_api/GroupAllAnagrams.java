package org.dsa.stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupAllAnagrams {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("eat","tea","tan","ate","nat","bat");
		                    
		Map<String, List<String>> collect = list.stream().collect(Collectors.groupingBy(str -> {
			char []ch = ((String) str).toCharArray();
			Arrays.sort(ch);
			return new String(ch);
		}));
		System.out.println(collect);
		
		groupAll(list);
		
		         	}
	
	static void groupAll(List<String> list) {
		Map<String ,List<String>> hm = new HashMap<String, List<String>>();
		for(int i=0;i<list.size();i++) {
		         char[] ch = list.get(i).toCharArray();
		         Arrays.sort(ch);
		         String temp = new String(ch);
		        if(hm.containsKey(temp)) {
                     hm.get(temp).add(list.get(i));
		        	
		        }
		        else {
		        	List<String> list2 = new ArrayList<String>();
		        	list2.add(list.get(i));
		         hm.put(temp,list2);
		        }
		}
		System.out.println(hm);
	}

}
