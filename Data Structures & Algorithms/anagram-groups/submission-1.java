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

   private String getKey(String s) {
        char[] characters = s.toCharArray();
        Arrays.sort(characters);
        // Convert the char array straight to a String without StringBuilder or autoboxing
        return new String(characters);
    }
}
