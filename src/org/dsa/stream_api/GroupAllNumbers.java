package org.dsa.stream_api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//group all numbers whose sum is equlas to same
public class GroupAllNumbers {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 12, 31, 100, 23, 41, 51, 57, 75, 19, 91);

		Map<Integer, List<Integer>> collect1 = list.stream().collect(Collectors.groupingBy((Integer n) -> {
			int sum = 0;
			while (n != 0) {
				sum = sum + (n % 10);
				n = n / 10;
			}
			return sum;
		}));
		System.out.println(collect1);

		Map<Integer, List<Integer>> collect2 = list.stream().collect(Collectors.groupingBy(new Main()::sum));
		System.out.println(collect2);

	}
}

class Main {

	public int sum(Integer n) {
		int sum = 0;
		while (n != 0) {
			sum = sum + (n % 10);
			n = n / 10;
		}
		return sum;
	}
}
