class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> anagram = new HashMap<>();
        for(String s: strs)
        {
             String key = getKey(s);
             anagram.computeIfAbsent(key, k->new ArrayList<String>());
             anagram.get(key).add(s);

        }

         List<List<String>> output = new ArrayList<>();
         for(String s : anagram.keySet())
         {
            output.add(anagram.get(s));
         }
         return output;
    }

    public String getKey(String s)
    {
        char[] characters = s.toCharArray();
       Arrays.sort(characters);
        StringBuilder sb = new StringBuilder();
        for(Character c: characters)
        {
            sb.append(c);
        }
        return sb.toString();
    }
}
