class Solution {

    // Hello world -> 2$5#Hello5#world
    //0$
    public String encode(List<String> strs) {
        String len = strs.size() + "$";
        StringBuilder res = new StringBuilder();
        StringBuilder pre = new StringBuilder();

        pre.append(len);
        for (String word : strs) {
            res.append((word.length()) + "#");
            res.append(word);
        }

        pre.append(res);
        System.out.println(pre);
        return pre.toString();
    }

    public List<String> decode(String str) {
        int in = str.indexOf("$");
        String len = str.substring(0, in);
        List<String> res = new ArrayList<>(Integer.valueOf(len)); 
    
        var array = str.toCharArray();
        String tmpLen = new String();
        String tmpWord = new String();
        int iTmpLen = 0;
        int begin = in+1;
        int end = in+1;
        while(end < str.length()) {
            while(str.charAt(end) != '#') {
                end++;
            }
            tmpLen = str.substring(begin, end);
            iTmpLen = Integer.valueOf(tmpLen);
            tmpWord = str.substring(end+1, end + 1+ iTmpLen);

            res.add(tmpWord.toString());
            begin = end + 1+ iTmpLen;
            end = begin;
        }

        return res;
    }
}
