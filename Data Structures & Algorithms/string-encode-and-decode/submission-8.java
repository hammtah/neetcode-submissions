class Solution {

    // Hello world -> 2$5#Hello5#world
    // [] -> 0$

    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();

        res.append(strs.size() + "$");
        for (String word : strs) {
            res.append(word.length() + "#" + word);
        }

        return res.toString();
    }

    public List<String> decode(String str) {
        int begin = str.indexOf("$");
        int len = Integer.parseInt(str.substring(0, begin));
        List<String> res = new ArrayList<>(len); 
    
        begin++; //skip '$'
        int end = begin;

        for(int i=0; i < len; i++) {
            while(str.charAt(end) != '#') {
                end++;
            }

            int wordLen = Integer.parseInt(str.substring(begin, end));
            end++;//skip delimiter
            String word = str.substring(end, end + wordLen);

            res.add(word.toString());
            begin = end + wordLen;
            end = begin;
        }

        return res;
    }
}
