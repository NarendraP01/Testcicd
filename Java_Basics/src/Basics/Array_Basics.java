package Basics;

public class Array_Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int numbers[] = new int[5];
		numbers[0] =1;
		numbers[1] =2;
		numbers[2] =3;
		numbers[3] =4;
		numbers[4] =5;

		System.out.println(numbers[0]);
		System.out.println(numbers[4]);

		for(int i=4;i<numbers.length;i--)
		{
		    System.out.println(numbers[i]);
		}
	}

}
