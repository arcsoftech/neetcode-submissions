class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
            for(String s : strs)
            {
                int len = s.length();
                sb.append(len);
                sb.append('#');
                sb.append(s);
            }
            return sb.toString();
    }

    public List<String> decode(String str) {
         List<String> res = new ArrayList<>();
    int i = 0;

    while (i < str.length()) {
        int j = i;
        // Find the '#' delimiter to isolate the length prefix
        while (str.charAt(j) != '#') {
            j++;
        }

        // Parse the length of the upcoming string
        int length = Integer.parseInt(str.substring(i, j));

        // Move pointer past '#' and extract the exact substring
        i = j + 1;
        res.add(str.substring(i, i + length));

        // Advance pointer to the start of the next encoded chunk
        i += length;
    }

    return res;
    }
}
