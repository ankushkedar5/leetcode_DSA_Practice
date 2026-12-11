class Solution {
    public int minTimeToVisitAllPoints(int[][] points) {
        int sec = 0;
        for(int i=1; i<points.length; i++) {
            int lastX = points[i-1][0];
            int lastY = points[i-1][1];

            int currentX = points[i][0];
            int currentY = points[i][1];

            int x = Math.abs(lastX - currentX);
            int y = Math.abs(lastY - currentY);

            sec += Math.max(x, y);
        }

        return sec;
    }
}