# DSA Prep

Daily Data Structures & Algorithms practice in **Java**, organized **pattern-wise**.

## Folder Structure

```text
dsa-prep/
├── two-pointers/
│   └── TwoSumII.java
├── .gitignore
└── README.md
```

## Problems Solved

| # | Problem | Pattern | Solution | Time | Space |
|---|---------|---------|----------|------|-------|
| 1 | Two Sum II - Input Array Is Sorted (LeetCode 167) | Two Pointers | [TwoSumII.java](two-pointers/TwoSumII.java) | O(n) | O(1) |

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
