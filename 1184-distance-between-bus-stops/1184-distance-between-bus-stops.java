class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int n = distance.length;

        int cw = 0;
        int i = start;
        while(i != destination) {
            cw += distance[i];
            i = (i + 1) % n;
        }

        int ccw = 0;
        i = start;
        while(i != destination) {
            i = (i - 1 + n) % n;
            ccw += distance[i];
        }

        return Math.min(cw, ccw);
    }
}