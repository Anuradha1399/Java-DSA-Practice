# LeetCode 62 – Unique Paths

## Problem
Given an `m x n` grid, find the number of unique paths from the top-left corner to the bottom-right corner.

You can move only:
- Right
- Down

## Approach: Recursion + Memoization (Top-Down DP)

At every cell, we have two possible choices:
- Move up by reducing `m`.
- Move left by reducing `n`.

**Recurrence relation:**

`f(m, n) = f(m-1, n) + f(m, n-1)`

**Base case:**

If `m == 1` or `n == 1`, return `1`.

We use a 2D DP array to store previously calculated results and avoid repeated recursive calls.

## Complexity Analysis

- Time Complexity: `O(m * n)`
- Space Complexity: `O(m * n)` for the DP array, plus recursion stack space.

## Example

Input: `m = 3, n = 3`

Output: `6`

## Language
Java