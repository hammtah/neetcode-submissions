class Solution {

    // Hello world -> 2$5#Hello5#world
    // [] -> 0$

    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();

        res.insert(0, strs.size() + "$");
        for (String word : strs) {
            res.append(word.length() + "#" + word);
        }

        return res.toString();
    }

    public List<String> decode(String str) {
        int begin = str.indexOf("$");
        int len = Integer.parseInt(str.substring(0, begin));
        List<String> res = new ArrayList<>(len); 
    
        int wordLen = 0;
        String word = new String();

        begin++; //skip '$'
        int end = begin;

        while(end < str.length()) {
            while(str.charAt(end) != '#') {
                end++;
            }

            System.out.println(len);
                        System.out.println(begin);
            System.out.println(end);

            wordLen = Integer.parseInt(str.substring(begin, end));
            end++;//skip delimiter
            word = str.substring(end, end + wordLen);

            res.add(word.toString());
            begin = end + wordLen;
            end = begin;
        }

        return res;
    }
}
