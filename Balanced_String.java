import java.util.*;

class BalancedString {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        // Read input string
        System.out.print("Enter a string: ");
        String str = sc.next();

        // Map to count occurrences of each character
        Map<Character, Integer> countMap = new HashMap<>();
        
        for (char c : str.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }

        boolean isBalanced=true;

        for(int count : countMap.values()){
            if(count%2!=0){
                isBalanced=false;
                break;
            }
        }

        if(isBalanced){
            System.out.println("The String is Balanced");
        }else{
            System.out.println("The String is not Balanced");
        }
    }
}