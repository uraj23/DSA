package org.dsa.stream_api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Grouping {
	
	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("java","raj","rakesh","jhon","Nancy","natories");
		
		Map<Character, List<String>> collect1 = list.stream().collect(Collectors.groupingBy(s -> s.charAt(0)));
		System.out.println(collect1);
		
		    Map<Character,Long> collect2=  list.stream().collect(Collectors.groupingBy(s->s.charAt(0),Collectors.counting()));
		    System.out.println(collect2);
		    
//		    String s ="hellowolrd";
//		    char[] ch = s.toCharArray();
//		    Arrays.stream(ch)
		    int a[] = {3,4,2,1,3,4,2,1,4,3,2,4,5,6};
		    Map<Integer, Long> collect3 = Arrays.stream(a).boxed().collect(Collectors.groupingBy(n -> n,Collectors.counting()));
		    System.out.println(collect3);
		
	}

}
