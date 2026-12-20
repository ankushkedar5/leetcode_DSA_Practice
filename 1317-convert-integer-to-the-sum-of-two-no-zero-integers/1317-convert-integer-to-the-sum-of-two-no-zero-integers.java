class Solution {
    public int[] getNoZeroIntegers(int n) {
        for(int a=1; a<n; a++) {
            int b = n - a;
            if(nonZero(a) && nonZero(b)) {
                return new int[] {a, b};
            }
        }
        return new int[] {};
    }

    boolean nonZero(int x) {
        while(x > 0) {
            int unit = x % 10;
            if(unit == 0) return false;
            x /= 10;
        }
        return true;
    }
}