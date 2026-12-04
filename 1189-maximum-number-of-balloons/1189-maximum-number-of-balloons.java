class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] freq = new int[26];

        for(char ch : text.toCharArray()) {
            freq[ch - 'a']++;
        }

        int max = 0;
        int idx = 0;

        while(idx < text.length()) {
            for(char ch : "balloon".toCharArray()) {
                if(freq[ch - 'a'] == 0) {
                    return max;
                }else {
                    freq[ch - 'a']--;
                }
            }
            max++;
            idx++;
        }

        return max;
    }
}