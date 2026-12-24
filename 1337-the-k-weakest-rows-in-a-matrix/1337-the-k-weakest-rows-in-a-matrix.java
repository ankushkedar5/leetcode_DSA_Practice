class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int[] soldiers = new int[mat.length];

        for(int i=0; i<mat.length; i++) {
            int totalSoldiers = 0;
            for(int soldier : mat[i]) {
                if(soldier == 0) break;
                totalSoldiers += soldier;
            }
            soldiers[i] = totalSoldiers;
        }

        int[] weakestRows = new int[k];
        for(int i=0; i<k; i++) {
            int weakest = 0;
            for(int j=0; j<soldiers.length; j++) {
                if(soldiers[j] < soldiers[weakest]) {
                    weakest = j;
                }
            }
            weakestRows[i] = weakest;
            soldiers[weakest] = Integer.MAX_VALUE;
        }

        return weakestRows;
    }
}