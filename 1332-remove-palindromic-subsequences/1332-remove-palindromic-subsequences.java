class Solution {

    public boolean isPalindrom(String str) {
        int start = 0;
        int end = str.length() - 1;
        while(start < end) {
            if(str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public int removePalindromeSub(String s) {
        if(isPalindrom(s)) return 1;
        return 2;
    }
}