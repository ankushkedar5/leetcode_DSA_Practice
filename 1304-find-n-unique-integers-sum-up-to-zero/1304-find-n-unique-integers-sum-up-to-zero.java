class Solution {
    public int[] sumZero(int n) {
        int[] arr = new int[n];
        
        int num = 1;
        for(int i=0; i<n/2; i++) {
            arr[i] = num++;
        }
        num -= 1;
        for(int j=n/2; j<n; j++) {
            arr[j] = num - 2 * num;
            num--;
        }
        
        if(n % 2 != 0) {
            arr[n-1] = 0;
        }
        return arr;
    }
}
