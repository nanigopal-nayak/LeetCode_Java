import java.util.*;

class GroupAnagrams 
{
    public static void main(String[] args) 
    {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = groupAnagrams(words);

        System.out.println(result);
    }

    public static List<List<String>> groupAnagrams(String[] strs) 
    {
        Map<String, List<String>> map = new HashMap<>();

        for (String word : strs) 
        {
            char[] chars = word.toCharArray();
            Arrays.sort(chars); 
            String key = new String(chars);

           if (!map.containsKey(key))  // If no list yet for this key
            {           
              map.put(key, new ArrayList<>());// create an empty list
            }
            map.get(key).add(word);// Add the word to the list

        }

        return new ArrayList<>(map.values());
    }
}

/*
1. List<List<String>> result
----------------------------
This is just a variable where we will store the final answer:

The outer list → contains groups.

Each inner list → contains strings that are anagrams of each other.

Example:

java
Copy code
[
  ["eat", "tea", "ate"],
  ["tan", "nat"],
  ["bat"]
]
*/