import java.util.*;

class short_zero_one
{
	public static void main(String[] args) 
	{
	   int[] arr = {0,1,1,0,1,0,0,1,0,0,1,1,0};

	   int count0=0;

	   for(int num:arr){
	   	  if(num==0)
	   	  {
	   	  	count0++;
	   	  }
	   }

	   for(int i=0;i<arr.length;i++)
	   {
	   	if(i<count0){
	   		arr[i]=0;
	   	}else{
	   		arr[i]=1;
	   	}
	   }
	   System.out.println(Arrays.toString(arr));	
	}
}