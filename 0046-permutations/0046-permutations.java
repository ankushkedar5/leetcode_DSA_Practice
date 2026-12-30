class Solution {
    public static void permutations(List<Integer> input, List<Integer> output, List<List<Integer>> result) {
        if(input.size() == 0) {
            result.add(new ArrayList<>(output));
            return;
        }

        for(int i=0; i<input.size(); i++) {
            int current = input.remove(i);
            output.add(current);

            permutations(input, output, result);

            output.remove(output.size() - 1);
            input.add(i, current);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> input = new ArrayList<>();

        for(int num : nums) input.add(num);
        permutations(input, new ArrayList<>(), result);

        return result;
    }
}