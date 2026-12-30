import java.util.ArrayList;
import java.util.List;

class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        // Step 1: Call the recursive function
        findCombinations(candidates, target, 0,
                         new ArrayList<>(), result);

        return result;
    }

    // Step 2: Find all possible combinations
    public void findCombinations(int[] candidates, int target,
                                 int index, List<Integer> current,
                                 List<List<Integer>> result) {

        // Step 3: Target reached
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Step 4: Explore candidates
        for (int i = index; i < candidates.length; i++) {

            // Step 5: Skip candidates greater than target
            if (candidates[i] > target) {
                continue;
            }

            // Step 6: Add the current candidate
            current.add(candidates[i]);

            // Step 7: Recursive call
            // Use the same index because repetition is allowed
            findCombinations(candidates, target - candidates[i],
                             i, current, result);

            // Step 8: Backtrack
            current.remove(current.size() - 1);
        }
    }
}
