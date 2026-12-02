class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] available = new int[26];
        for(char ch : chars.toCharArray()) {
            available[ch -  'a']++;
        }

        int len = 0;
        for(String word : words) {
            int[] need = new int[26];
            boolean contain = true;

            for(char ch : word.toCharArray()) {
                int idx = ch - 'a';
                need[idx]++;

                if(need[idx] > available[idx]) {
                    contain = false;
                    break;
                }
            }

            if(contain) {
                len += word.length();
            }
        }
        return len;
    }
}