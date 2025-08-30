import java.util.*;

class RomanToNumber
{
	public static void main(String[] args) 
	{
		String [] roman={"III", "IX", "LVIII", "MCMXCIV"};

		for(String r:roman){
			System.out.println(r+"->"+toNumber(r));
		} 
	}

	public static int toNumber(String s)
	{
		Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int total=0;
        int prev=0;

        for(int i=s.length();i>=0;i--)
        {
        	int curr=map.get(s.charAt(i));

        	if(curr < prev)
        	{
        		total-=curr;
        	}else{
        		total+=curr;
        	}
        	prev=curr;
        }
        return total;
	}
}