import java.util.*;

class NumberToRoman
{
	public static void main(String[] args) 
	{
	  int [] nums={3, 9, 58, 1994};

	  for(int n:nums){
	  	System.out.println(n+"->"+toRoman(n));
	  }	
	}

	public static String toRoman(int num)
	{
		String [] romans={"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

		int [] values={1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

		StringBuilder result = new StringBuilder();

		for(int i = 0; i < values.length; i++){
			while(num>=values[i]){
				num-=values[i];
				result.append(romans[i]); 
			}
		}
		return result.toString();
	}
}