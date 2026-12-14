class Solution {
    public int findSpecialInteger(int[] arr) {

        int maxCount = 0;
        int ans = 0;

        int first = 0; 
        int second = 0;

        int count = 0;
        while(second < arr.length) {
            
            if(arr[second] == arr[first]) {
                count++;
                second++;
            }
            else {
                if(count > maxCount) {
                    maxCount = count;
                    ans = first;
                }
                first = second;
                count = 0;
            }
        }
        return count == 0 ? arr[ans] : (count > maxCount ? arr[first] : arr[ans]);
    }
}