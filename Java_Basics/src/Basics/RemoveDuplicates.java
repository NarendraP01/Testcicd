package Basics;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {


	public static void unique()
	{
		String[] arr = {"apple", "banana", "orange", "apple", "banana"};
		Set<String> seen = new LinkedHashSet<>(Arrays.asList(arr));
		System.out.println(seen);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] numb = {1,2,3,4,5,3,4,5,6,7};
		 
		 Set<Integer>seen = new HashSet<>();
		 Set<Integer>duplicate = new HashSet<>();
		 
		 for(int a=0;a<numb.length;a++)
		 {
			 if(!seen.add(numb[a]))
			 {
				 duplicate.add(numb[a]);
			 }
		 }
		 System.out.println(duplicate);
		 unique();
}}
