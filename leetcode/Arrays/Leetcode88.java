/*
 * LEETCODE 88 — MERGE SORTED ARRAY
 * Difficulty: Easy
 * Topics: Arrays, Two Pointers, In-place Algorithm
 *
 * ============================ QUESTION ============================
 *
 * You are given two integer arrays nums1 and nums2, sorted in
 * non-decreasing order, and two integers m and n.
 *
 * - The first m elements of nums1 are valid elements.
 * - nums1 has length m + n; its last n positions are empty space
 *   (represented by 0) and must be ignored initially.
 * - nums2 contains n valid elements.
 *
 * Merge nums1 and nums2 into one sorted array, storing the result
 * directly inside nums1. Do not return a new array.
 *
 * Example:
 * Input:  nums1 = [1, 2, 3, 0, 0, 0], m = 3
 *         nums2 = [2, 5, 6],         n = 3
 * Output: nums1 = [1, 2, 2, 3, 5, 6]
 *
 * Constraints:
 * - nums1.length == m + n
 * - nums2.length == n
 * - 0 <= m, n <= 200
 * - 1 <= m + n <= 200
 * - -10^9 <= nums1[i], nums2[j] <= 10^9
 *
 * ============================== NOTES ==============================
 *
 * APPROACH: THREE POINTERS (MERGE FROM RIGHT TO LEFT)
 *
 * Both arrays are already sorted. Therefore, their largest remaining
 * elements are at their last valid positions. Put the larger element
 * into the last free position of nums1, then move the relevant pointer
 * backwards.
 *
 * Pointers:
 *   i = m - 1       -> last valid element in nums1
 *   j = n - 1       -> last element in nums2
 *   k = m + n - 1   -> last available position in nums1
 *
 * Steps:
 * 1. Initialize i, j, and k as shown above.
 * 2. Continue while j >= 0 (all elements of nums2 must be copied).
 * 3. If i >= 0 and nums1[i] > nums2[j]:
 *      - Copy nums1[i] to nums1[k].
 *      - Decrease i.
 *    Otherwise:
 *      - Copy nums2[j] to nums1[k].
 *      - Decrease j.
 * 4. Decrease k after every placement.
 *
 * WHY START FROM THE END?
 * The extra empty positions are at the end of nums1. Filling from the
 * back prevents us from overwriting valid elements that we still need
 * to compare.
 *
 * WHY IS THE LOOP CONDITION j >= 0?
 * Once nums2 is fully copied, any remaining elements in nums1 are
 * already in their correct positions. But if nums1 runs out first,
 * the remaining nums2 elements must still be copied.
 *
 * DRY RUN:
 * Initial: nums1 = [1, 2, 3, 0, 0, 0], nums2 = [2, 5, 6]
 *          i = 2, j = 2, k = 5
 *
 * Compare 3 and 6 -> place 6 at index 5
 * nums1 = [1, 2, 3, 0, 0, 6]
 *          i = 2, j = 1, k = 4
 *
 * Compare 3 and 5 -> place 5 at index 4
 * nums1 = [1, 2, 3, 0, 5, 6]
 *          i = 2, j = 0, k = 3
 *
 * Compare 3 and 2 -> place 3 at index 3
 * nums1 = [1, 2, 3, 3, 5, 6]
 *          i = 1, j = 0, k = 2
 *
 * Compare 2 and 2 -> place nums2's 2 at index 2
 * nums1 = [1, 2, 2, 3, 5, 6]
 *          i = 1, j = -1, k = 1
 *
 * j is now -1, so the loop stops.
 * Final answer: [1, 2, 2, 3, 5, 6]
 *
 * EDGE CASES:
 * 1. n == 0: nums2 is empty; nums1 is already sorted, so no work
 *    is needed.
 * 2. m == 0: nums1 has no valid elements; all elements of nums2 are
 *    copied into nums1.
 * 3. nums1[i] == nums2[j]: the else branch copies nums2[j]. Either
 *    equal value can occupy the current position and the result stays
 *    sorted.
 *
 * COMPLEXITY:
 * Time:  O(m + n) — each element is processed at most once.
 * Space: O(1)     — only three integer pointers are used; merging is
 *                   performed inside nums1.
 *
 * ============================ SOLUTION =============================
 */

import java.util.Arrays;

class Leetcode88 {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        merge(nums1, 3, nums2, 3);
        System.out.println(Arrays.toString(nums1));

        int[] nums3 = {1};
        int[] nums4 = {};
        merge(nums3, 1, nums4, 0);
        System.out.println(Arrays.toString(nums3));

        int[] nums5 = {0};
        int[] nums6 = {1};
        merge(nums5, 0, nums6, 1);
        System.out.println(Arrays.toString(nums5));
    }
}
