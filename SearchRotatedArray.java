
class Solution {
    public int search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        // Step 1: Apply Binary Search
        while(left <= right) {

            int mid = left + (right - left) / 2;

            // Step 2: Check if target is found
            if(nums[mid] == target) {
                return mid;
            }

            // Step 3: Check if left half is sorted
            if(nums[left] <= nums[mid]) {

                if(target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                }
                else {
                    left = mid + 1;
                }
            }

            // Step 4: Right half is sorted
            else {

                if(target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                }
                else {
                    right = mid - 1;
                }
            }
        }

        // Step 5: Target not found
        return -1;
    }
}
