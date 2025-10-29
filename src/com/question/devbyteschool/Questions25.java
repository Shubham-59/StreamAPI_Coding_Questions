package com.question.devbyteschool;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Questions25 {

	public static void main(String[] args) {
		System.out.println("Question 01-:Given this list of Find the first element of the list by stream API");
		List<Integer> list = Arrays.asList(77, 20, 30, 40, 66, 88, 99, 31, 35, 50, 55, 55, 20);
		Optional<Integer> firstElement = list.stream().findFirst();
		if (firstElement.isPresent()) {
			System.out.println(firstElement.get());
		}
		// or
		list.stream().findFirst().ifPresent(System.out::println);
		System.out.println("Q02-:Given list of Find the total no of  element present in the list by stream API");
		long no = list.stream().count();// count return type is long
		System.out.println(no);
		// or we haveto follow this way only
		System.out.println(list.stream().count());

		System.out.println(
				"Q03-:Given list of Find the total no count of even and odd element present in the list by stream API");
		long evenCount = list.stream().filter(x -> x % 2 == 0).count();
		long oddCount = list.stream().filter(x -> x % 2 != 0).count();
		System.out.println("Even count: " + evenCount);
		System.out.println("Odd count: " + oddCount);
		// or
		Map<Object, Long> result = list.stream()
				.collect(Collectors.groupingBy(x -> (x % 2 == 0) ? "Even" : "Odd", Collectors.counting()));
		System.out.println("By one line new way" + "--" + result);

		System.out.println("Q4-:Given list of Find the number is starting with 5 by stream API");
		// we have method startsWith but its string class Method so we have to convert
		// int to string by-toString method
		list.stream().filter(x -> x.toString().startsWith("5")).forEach(System.out::println);

		System.out.println("Q5-:Given list Find the duplicate number stream API");
		//

		System.out.println("Q6:Given list -> Find the max and min integer number by stream API");
		Optional<Integer> maxNo = list.stream().collect(Collectors.maxBy(Comparator.naturalOrder()));
		System.out.println(maxNo);

		// min
		Optional<Integer> minNo = list.stream().collect(Collectors.minBy(Comparator.naturalOrder()));
		System.out.println(minNo);
		Optional<Integer> maxx = list.stream().max(Integer::compareTo);
		System.out.println(maxx);
		Optional<Integer> minn = list.stream().min(Integer::compareTo);
		System.out.println(minn);

		System.out.println("Q7-:In Given list sort the elemeny by dec order by using stream API");
		list.stream().sorted().forEach(System.out::println);
		//asc
		System.out.println("Asending reverse Order ");
		list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
	System.out.println("Q8-:Check the Array contain the duplicate value or not "
	+ "if yes find the duplicte value and count the duplicte value and removeduplicate value by using stream API");
		int[] arr= {1,2,3,4,5,6,7,20,1,2,3};
		if(Arrays.stream(arr).distinct().count()!=arr.length)
		{
			System.out.println("Contain duplicte");
		}
		Arrays.stream(arr).distinct();
		System.out.println("Q9-:In Given list perform the Operation of sequre of each element and print only that <50 by using stream API");
		List<Integer> li = Arrays.asList(5,7, 10, 20, 4, 3, 88, 99, 31, 35, 50, 55, 55, 20);
		li.stream().map(x->x*x).filter(x->x<50).forEach(System.out::println);
		
		 System.out.println("Q10-:wrt the program to sort an array and converted that sorted array into stream using stream API");
	     Arrays.sort(arr);
	     Arrays.stream(arr).forEach(System.out::println);
		
	     System.out.println("Q11-:wrt the program convert string word to upperCase ");
	     List<String> st=Arrays.asList("ak","shub","allok","fine");
	     st.stream().map(x->x.toUpperCase()).forEach(System.out::println);
	     
	     System.out.println("Q12-:wrt the program to find the maximun element in array ");
	     int[] number= {1,2,3,4,5,6,7,20,1,2,3}; 
	     Arrays.stream(arr).max().ifPresent(System.out::println);
		
	     System.out.println("Q13-:wrt the java prg to concatenate of two stream");
		 Stream<Integer> s1= Stream.of(1,2,3,4,5);
		 Stream<Integer> s2= Stream.of(5,6,7,8,9);
		 Stream.concat(s1,s2).forEach(System.out::println);
		 
		 System.out.println("Q14-:wrt the java prg to print the 10 randon number");
		 Random rendon=new Random();
		 
		 
		 
		
		
		
	}
}
