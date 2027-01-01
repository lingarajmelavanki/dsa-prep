# DSA Prep

Daily Data Structures & Algorithms practice in **Java**, organized **pattern-wise**.

## Folder Structure

```text
dsa-prep/
├── two-pointers/
│   ├── 3sum.java
│   ├── cwmw.java
│   ├── moveZeros.java
│   ├── sortColors.java
│   ├── trappingrainwater.java
│   └── TwoSumII.java
├── .gitignore
└── README.md
```

## Problems Solved

| # | Problem | Pattern | Solution | Time | Space |
|---|---------|---------|----------|------|-------|
| 1 | Two Sum II - Input Array Is Sorted (LeetCode 167) | Two Pointers | [TwoSumII.java](two-pointers/TwoSumII.java) | O(n) | O(1) |
| 2 | 3Sum (LeetCode 15) | Two Pointers | [3sum.java](two-pointers/3sum.java) | O(n²) | O(1)* |
| 3 | Sort Colors (LeetCode 75) | Two Pointers | [sortColors.java](two-pointers/sortColors.java) | O(n) | O(1) |
| 4 | Move Zeroes (LeetCode 283) | Two Pointers | [moveZeros.java](two-pointers/moveZeros.java) | O(n) | O(1) |
| 5 | Container With Most Water (LeetCode 11) | Two Pointers | [cwmw.java](two-pointers/cwmw.java) | O(n) | O(1) |
| 6 | Trapping Rain Water (LeetCode 42) | Two Pointers / Prefix-Suffix Max | [trappingrainwater.java](two-pointers/trappingrainwater.java) | O(n) | O(n) |

*Excluding the output list and sorting stack space.

## Notes

### Two Pointers

#### 1. Two Sum II - Input Array Is Sorted (`TwoSumII.java`)
- **Problem:** Given a **1-indexed** sorted array `numbers` and a `target`, find two numbers that add up to `target` and return their indices.
- **Approach:** Use two pointers starting at opposite ends (`left = 0`, `right = n - 1`).
  - If `numbers[left] + numbers[right] == target`, return `{left + 1, right + 1}`.
  - If the sum is **greater** than `target`, decrement `right` to get a smaller sum.
  - If the sum is **smaller** than `target`, increment `left` to get a larger sum.
- **Why it works:** Because the array is sorted, moving `left` forward only increases the sum and moving `right` backward only decreases it—avoiding a nested `O(n²)` loop.
- **Complexity:** `O(n)` time, `O(1)` extra space.
- **Fallback:** Returns `{-1, -1}` if no pair matches the target.

#### 2. 3Sum (`3sum.java`)
- **Problem:** Given an integer array `nums`, return all unique triplets `[nums[i], nums[l], nums[r]]` whose sum is `0`.
- **Approach:** Sort the array, fix one element `nums[i]`, and run a two-pointer scan (`l = i + 1`, `r = n - 1`) on the remaining subarray to find pairs summing to `-nums[i]`.
  - **Early exit:** Since the array is sorted, if `nums[i] > 0`, no remaining triplet can sum to `0`, so `break`.
  - **Avoid duplicates:** Skip repeated `nums[i]` values (`nums[i] == nums[i - 1]`), and after recording a valid triplet, skip duplicate `nums[l]` and `nums[r]` values before moving both pointers inward.
  - If `sum > 0`, decrement `r`; if `sum < 0`, increment `l`.
- **Complexity:** `O(n²)` time (`O(n log n)` sort + `O(n)` two-pointer scan per `i`), `O(1)` extra space excluding the output list and sorting stack.

#### 3. Sort Colors (`sortColors.java`)
- **Problem:** Given an array `nums` containing only `0`, `1`, and `2`, sort it in-place in a single pass without using a library sort.
- **Approach (Dutch National Flag):** Maintain three pointers—`low`, `mid`, and `high`—that partition the array into four regions:
  - `[0 .. low - 1]` → all `0`s
  - `[low .. mid - 1]` → all `1`s
  - `[mid .. high]` → unknown elements
  - `[high + 1 .. n - 1]` → all `2`s
- **Rules while `mid <= high`:**
  - `nums[mid] == 0`: swap with `low`, increment both `low` and `mid`.
  - `nums[mid] == 1`: already in place, increment `mid`.
  - `nums[mid] == 2`: swap with `high`, decrement `high` (**do not** increment `mid` because the swapped-in value still needs to be checked).
- **Complexity:** `O(n)` time (single pass), `O(1)` extra space.

#### 4. Move Zeroes (`moveZeros.java`)
- **Problem:** Given an integer array `nums`, move all `0`s to the end in-place while maintaining the relative order of the non-zero elements.
- **Approach (Slow / Fast Two Pointers):** Keep a `slow` pointer marking the next position for a non-zero element, and scan with `fast` from `0` to `nums.length - 1`.
  - Whenever `nums[fast] != 0`, swap `nums[slow]` and `nums[fast]`, then increment `slow`.
- **Why it works:** Every element before `slow` is guaranteed to be non-zero in its original order, and every element between `slow` and `fast - 1` is `0`.
- **Complexity:** `O(n)` time (single pass), `O(1)` extra space.

#### 5. Container With Most Water (`cwmw.java`)
- **Problem:** Given an array `height` of vertical lines, find two lines that together with the x-axis form a container holding the maximum amount of water.
- **Approach (Opposite-End Two Pointers):** Start with `left = 0` and `right = height.length - 1`.
  - Compute `area = Math.min(height[left], height[right]) * (right - left)` and update `maxArea`.
  - Move the pointer at the **shorter** line inward (`left++` if `height[left] <= height[right]`, else `right--`).
- **Why it works:** As the pointers move inward, width strictly decreases. Moving the taller line cannot increase the limiting height, so only moving the shorter line can potentially find a taller boundary and larger area.
- **Complexity:** `O(n)` time (single pass), `O(1)` extra space.

#### 6. Trapping Rain Water (`trappingrainwater.java`)
- **Problem:** Given an elevation map `height` where each bar has width `1`, compute how much rainwater can be trapped after raining.
- **Approach (Prefix / Suffix Max Arrays):**
  - Build `leftMax[i]` = tallest bar from index `0` to `i`.
  - Build `rightMax[i]` = tallest bar from index `i` to `n - 1`.
  - At each index `i`, water level is `Math.min(leftMax[i], rightMax[i])`, and trapped water above bar `i` is `waterLevel - height[i]`.
- **Why it works:** Water trapped above any bar is bounded by the shorter of the tallest walls to its left and right.
- **Complexity:** `O(n)` time (three linear passes), `O(n)` extra space for `leftMax` and `rightMax`. *(Can also be done in `O(1)` space with an opposite-end two-pointer variant.)*
