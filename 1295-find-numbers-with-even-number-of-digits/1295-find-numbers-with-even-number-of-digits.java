class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i=0; i<nums.length; i++) {

            int temp = nums[i];
            int digits = 0;
            while(temp > 0) {
                digits++;
                temp = temp / 10;
                
            }
            count += digits % 2 == 0 ? 1 : 0;
        }
        return count;
    }
}