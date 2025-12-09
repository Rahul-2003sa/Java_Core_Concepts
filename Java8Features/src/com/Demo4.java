package com;

import java.util.*;

public class Demo4 {
	public static void main(String args[]) {
		List<Integer> nums=Arrays.asList(12,34,56,56,78,23,23,122,11,5);
		nums.stream().forEach(System.out::println);
		
		System.out.println("------------Even-----------------");
		nums.stream().filter(n->n%2==0).forEach(System.out::println);
		System.out.println("------------Sorted-----------------");
		nums.stream().sorted().forEach(System.out::println);
		System.out.println("------------Distinct-----------------");
		nums.stream().distinct().forEach(System.out::println);
		
		nums.stream()
			.filter(n->n%2==0)
			.sorted()
			.distinct()
			.limit(3)
			.skip(1)
			.forEach(System.out::println);
		System.out.println("--------------Reverese ordre------------");
		nums.stream()
		
		.sorted(Comparator.reverseOrder())
		.distinct()
		
		.skip(1)
		.forEach(System.out::println);
			
	}
}
