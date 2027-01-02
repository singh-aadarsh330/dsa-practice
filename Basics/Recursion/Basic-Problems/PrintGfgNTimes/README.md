# Print GFG n times

## Problem
Print `GFG` `N` times separated by spaces **without using loops** (using recursion).

- **Source:** GeeksforGeeks (Basic Recursion)
- **Topic:** `Basics/Recursion/Basic-Problems`

## Approach
Use a simple recursive function `printGfg(int N)`:
1. **Base case:** If `N <= 0`, return immediately.
2. **Work:** Print `"GFG "`.
3. **Recursive call:** Call `printGfg(N - 1)`.

## Complexity
- **Time Complexity:** `O(N)`
- **Space Complexity:** `O(N)` (recursion call stack)

## Example
- Input: `N = 5`
- Output: `GFG GFG GFG GFG GFG `
