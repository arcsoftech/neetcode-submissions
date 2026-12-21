class Solution {

    // Encoding method
    public String encode(List<String> strs) {
        StringBuilder encodedString = new StringBuilder();
        
        for (String s : strs) {
            encodedString.append(s.length()).append('#').append(s);  // Store length and string
        }
        
        return encodedString.toString();
    }

    // Decoding method
    public List<String> decode(String str) {
        List<String> decodedList = new ArrayList<>();
        int i = 0;
        
        while (i < str.length()) {
            // Find the position of the '#' character which separates the length from the string
            int len = 0;
            while (str.charAt(i) != '#') {
                len = len * 10 + (str.charAt(i) - '0');  // Convert length string to integer
                i++;
            }
            i++;  // Skip the '#' character
            decodedList.add(str.substring(i, i + len));  // Extract the string using the length
            i += len;  // Move the index forward by the length of the current string
        }
        
        return decodedList;
    }
}
