class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);

        int minDiff = Integer.MAX_VALUE;
        List<List<Integer>> pairs = new ArrayList<>();

        for(int i=1; i<arr.length; i++) {
            int diff = arr[i] - arr[i-1];
            minDiff = diff < minDiff ? diff : minDiff;
        }

        for(int i=1; i<arr.length; i++) {
            if(arr[i] - arr[i-1] == minDiff) {
                pairs.add(List.of(arr[i-1], arr[i]));
            }
        }
        return pairs;
    }
}