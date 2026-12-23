//LeetCode 1007 – Minimum Domino Rotations For Equal Row
/*Approach: Greedy
We need to make either the top row or bottom row contain the same number using the minimum rotations.

Key observation: The final common number must be either tops[0] or bottoms[0].

Why? The first domino must eventually have that common number on either its top or bottom.

Steps:
1. Try making every top value equal to tops[0].
2. Try making every top value equal to bottoms[0].
3. For each candidate:
   - If neither side of a domino contains the candidate, return -1.
   - If the top doesn't contain it, rotate the domino to bring the bottom value to the top.
4. Return the minimum rotations among valid candidates.
- Time Complexity: \(O(n)\) — We traverse the arrays at most twice.
- Space Complexity: \(O(1)\) — Only a few variables are used.
*/
class Solution {
    public void duplicateZeros(int[] arr) {
        int zeroes = 0;
        int n = arr.length;

        for (int num : arr) {
            if (num == 0) zeroes++;
        }

        int i = n - 1;
        int j = n + zeroes - 1;

        while (i >= 0) {
            if (j < n) arr[j] = arr[i];

            if (arr[i] == 0) {
                j--;
                if (j < n) arr[j] = 0;
            }

            i--;
            j--;
        }
    }
}
