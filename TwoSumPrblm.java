//Input array: {7, 3, 8, 2, 5, 1}, Target: 9
//Output: The pair is: [7, 2] and [8, 1]

import java.util.*;  

class TwoSumPrblm
{
	public static void main(String[] args) 
	{
	   int[] arr={7,3,8,2,5,1};
	   int target=9;

	   for(int i=0;i<arr.length;i++)
	   {
	   	for(int j=i+1;j<arr.length;j++)
	   	{
          if(arr[i]+arr[j]==target)
          {
          	System.out.println("The pair is:-["+arr[i]+","+arr[j]+"]");
          }
	   	}
	   }	
	}
}