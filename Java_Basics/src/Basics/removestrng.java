package Basics;

public class removestrng {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,2,3,3,3,3,3,3,6};
		int n = arr.length;
		
		for(int i =0;i<n;i++)
		{
			for(int j=i+1;j<n;j++)
			{
				if(arr[i]==arr[j])
				{
					for(int k=j;k<n-1;k++)
					{
						arr[k]=arr[k+1];
					}
					n--;
					j--;
				}
			}
		System.out.println(arr[i]+ " ");
		}
		
		
}}
