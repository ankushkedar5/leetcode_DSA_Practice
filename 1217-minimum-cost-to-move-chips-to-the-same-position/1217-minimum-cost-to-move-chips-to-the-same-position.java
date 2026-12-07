class Solution {
    public int minCostToMoveChips(int[] position) {
        int evenCount = 0;
        for(int num : position) {
            if(num % 2 == 0) {
                evenCount++;
            }
        }

        int oddCount = 0;
        for(int num : position) {
            if(num % 2 != 0) {
                oddCount++;
            }
        }

        return evenCount < oddCount ? evenCount : oddCount;
    }
}