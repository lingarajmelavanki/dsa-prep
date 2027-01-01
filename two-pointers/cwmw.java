// Problem: Container With Most Water (LeetCode 11)
// Pattern: Two Pointers (Opposite Ends)
// Time: O(n) | Space: O(1)

class Solution {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;
        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int width = right - left;
            int area = h * width;
            maxArea = Math.max(maxArea, area);
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }

        }

        return maxArea;
    }
}
