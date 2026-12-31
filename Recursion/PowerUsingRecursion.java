
/*
 * Problem: Calculate n raised to power p (n^p)
 *
 * Approach: Recursion
 *
 * Logic:
 * n^p = n * n^(p-1)
 *
 * Base Condition:
 * n^0 = 1
 *
 * Time Complexity: O(p)
 * Space Complexity: O(p) - Recursion Stack
 */

class Solution {

    public int recursivePower(int n, int p) {

        // Base condition: Any non-zero number raised to 0 is 1
        if (p == 0) {
            return 1;
        }

        // Recursive call: Reduce power by 1
        return n * recursivePower(n, p - 1);
    }
}
