package Basics;

import java.util.Arrays;

public class wordcount {

	public static void wrdcount()
	{
		String Sentence = "My Name is Narendra";
		
		String[] word = Sentence.split("");
		
		System.out.println(word);
	}
	
	public static void strgwordcount()
	{
		String Sentence = "My Name is Narendra";
		
		char[] arr=Sentence.toCharArray();
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length;i++)
		{
			int count=0;			
			//if()
			
			
		}
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	}

}
