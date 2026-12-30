// Problem: 3Sum (LeetCode 15)
// Pattern: Two Pointers
// Time: O(n^2) | Space: O(1) extra (excluding output and sort stack)

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {

            if (nums[i] > 0)
                break;

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int l = i + 1;
            int r = n - 1;

            while (l < r) {

                int sum = nums[i] + nums[l] + nums[r];

                if (sum == 0) {

                    res.add(Arrays.asList(
                            nums[i], nums[l], nums[r]));

                    while (l < r && nums[l] == nums[l + 1])
                        l++;
                    while (l < r && nums[r] == nums[r - 1])
                        r--;

                    l++;
                    r--;
                }

                else if (sum > 0) {
                    r--;
                }

                else {
                    l++;
                }
            }
        }

        return res;
    }
}
