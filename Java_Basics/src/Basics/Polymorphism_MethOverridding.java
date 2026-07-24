package Basics;

public class Polymorphism_MethOverridding {

	public static void countchar()
	{
		String str  ="Deepa";
		int count=0;
		
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)=='a')
			{
				count++;
			}
		}
		System.out.println(count);
	}
	 
	 public static void reversenumb()
	 {
		 int numb=54321;
		 int reverse =0;
		 
		 while(numb!=0)
		 {
			 int digit = numb%10;
			 reverse = reverse*10+digit;
			 numb=numb/10;
			 System.out.println(reverse);
		 }
	 }
	public static void factorial()
	{
		int numb =5;
		int factorial =1;
		
		for(int i=1;i<=numb;i++)
		{
			factorial = factorial*i;
		}
		System.out.println(factorial);
	}
		
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		reversenumb();
		//countchar();
}}
