class Solution {
    public int[] decompressRLElist(int[] nums) {
        int totalSize = 0;
        for(int i=0; i<nums.length; i+=2) {
            totalSize += nums[i];
        }

        int[] ans = new int[totalSize];
        int idx = 0;
        for(int i=0; i<nums.length; i+=2) {
             int freq = nums[i];
             int value = nums[i+1];
            // for(int j=0; j<freq; j++) {
            //     ans[idx++] = value;
            // }
            Arrays.fill(ans, idx, idx + freq, value);
            idx += freq;
        }
        return ans;
    }
}