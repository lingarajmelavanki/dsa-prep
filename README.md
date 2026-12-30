# DSA Prep

Daily Data Structures & Algorithms practice in **Java**, organized **pattern-wise**.

## Folder Structure

```text
dsa-prep/
├── two-pointers/
│   ├── 3sum.java
│   └── TwoSumII.java
├── .gitignore
└── README.md
```

## Problems Solved

| # | Problem | Pattern | Solution | Time | Space |
|---|---------|---------|----------|------|-------|
| 1 | Two Sum II - Input Array Is Sorted (LeetCode 167) | Two Pointers | [TwoSumII.java](two-pointers/TwoSumII.java) | O(n) | O(1) |
| 2 | 3Sum (LeetCode 15) | Two Pointers | [3sum.java](two-pointers/3sum.java) | O(n²) | O(1)* |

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
