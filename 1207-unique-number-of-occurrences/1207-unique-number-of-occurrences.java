class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for(int num : arr) {
            freq.put(num, freq.getOrDefault(num,0) + 1);
        }

        for(int num : freq.values()) {
            set.add(num);
        }
        return freq.size() == set.size();
    }
}