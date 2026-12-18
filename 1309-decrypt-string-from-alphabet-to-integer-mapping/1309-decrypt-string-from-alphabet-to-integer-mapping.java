class Solution {
    public String freqAlphabets(String s) {
        StringBuilder sb = new StringBuilder();
        int idx = s.length() - 1;
        while(idx >= 0) {
            if(s.charAt(idx) == '#') {
                int num = Integer.valueOf(s.substring(idx-2,idx));
                char ch = (char) ('a' + num - 1);
                idx -= 3;
                sb.insert(0, ch);
            }
            else {
                int num = s.charAt(idx) - '0';
                char ch = (char) ('a' + num -1);
                sb.insert(0, ch);
                idx--;
            }  
        }
        return sb.toString();
    }
}