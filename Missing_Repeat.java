import java.util.*;
class Missing_Repeat
{
	public static void main(String[] args) 
	{
	  int [][]arr={{9,1,3},{7,8,8},{4,6,5}};
	  int expected_sum=45;
	  int current_sum=0;

	  Set<Integer> num = new HashSet<>();

	  for(int i=0;i<3;i++)
	  {
	  	for(int j=0;j<3;j++)
	  	{
	  		int value=arr[i][j];
	  		if(num.contains(value))
	  		{
	  			System.out.println("repeted is "+value);
	  		}else{
              num.add(value);
              current_sum+=value;
	  		}
	  	}
	  }
	  int missing=expected_sum-current_sum;
	  System.out.println("Missing is:="+missing);
	}
}