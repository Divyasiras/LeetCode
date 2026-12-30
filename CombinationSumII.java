import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        // Step 1: Sort the array
        Arrays.sort(candidates);

        // Step 2: Call the recursive function
        findCombinations(candidates, target, 0,
                         new ArrayList<>(), result);

        return result;
    }

    // Step 3: Find unique combinations using Backtracking
    public void findCombinations(int[] candidates, int target,
                                 int index, List<Integer> current,
                                 List<List<Integer>> result) {

        // Step 4: Target reached
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Step 5: Explore candidates
        for (int i = index; i < candidates.length; i++) {

            // Step 6: Skip duplicate elements
            if (i > index && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Step 7: Stop if candidate exceeds target
            if (candidates[i] > target) {
                break;
            }

            // Step 8: Add current candidate
            current.add(candidates[i]);

            // Step 9: Recursive call with next index
            findCombinations(candidates, target - candidates[i],
                             i + 1, current, result);

            // Step 10: Backtrack
            current.remove(current.size() - 1);
        }
    }
}
