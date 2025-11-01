/**
 * 题目名称：使用给定数字集合构造不超过 N 的最大数
 *
 * 【题目描述】
 * 给定一个正整数 N，以及一个可用数字集合 A（由若干个不同的数字组成，例如 [2, 4, 9]），
 * 请你使用这些数字中的任意数字，构造一个不超过 N 的最大正整数。
 *
 * 你可以重复使用集合中的任意数字多次，但生成的数字不能包含集合外的数字，
 * 也不能大于 N。如果无法构造出与 N 位数相同且不超过 N 的数字，
 * 可以考虑构造位数更少的最大可能数。
 *
 * 【输入描述】
 * - 整数 n：表示目标上限数
 * - 整数数组 a：表示可用数字集合（元素范围 0-9，且不重复）
 *
 * 【输出描述】
 * 输出一个整数，表示可以构造出的最大数。
 *
 * 【示例】
 * 示例 1：
 * 输入：
 * n = 23132
 * a = [2, 4, 9]
 * 输出：
 * 22999
 * 解释：
 * - 23132 的首位是 2，集合中有 2；
 * - 第二位 3 不在集合中，选比 3 小的最大数字 2；
 * - 后续位填最大数字 9；
 * - 结果为 22999。
 *
 * 示例 2：
 * 输入：
 * n = 21132
 * a = [2, 4, 9]
 * 输出：
 * 9999
 * 解释：
 * 无法构造 5 位数不超过 21132 的数，只能构造 4 位最大数 9999。
 *
 * 【约束条件】
 * - 1 <= n <= 10^9
 * - 1 <= a.length <= 10
 * - a 中元素互不相同，且范围为 [0, 9]
 */

import java.util.Arrays;

public class Solution {
    public static int getMaxNumber(int n, int[] a) {
        Arrays.sort(a);
        String nStr = String.valueOf(n);
        StringBuilder result = new StringBuilder();
        boolean found = dfs(0, true, result, nStr, a);
        if (found && result.length() > 0) {
            return Integer.parseInt(result.toString());
        } else {
            StringBuilder fallback = new StringBuilder();
            for (int i = 0; i < nStr.length() - 1; i++) {
                fallback.append(a[a.length - 1]);
            }
            return fallback.length() > 0 ? Integer.parseInt(fallback.toString()) : -1;
        }
    }

    private static boolean dfs(int idx, boolean equal, StringBuilder current, String nStr, int[] a) {
        if (idx == nStr.length()) {
            return true;
        }
        int targetDigit = nStr.charAt(idx) - '0';
        if (!equal) {
            for (int i = idx; i < nStr.length(); i++) {
                current.append(a[a.length - 1]);
            }
            return true;
        }
        for (int i = a.length - 1; i >= 0; i--) {
            if (a[i] == targetDigit) {
                current.append(a[i]);
                if (dfs(idx + 1, true, current, nStr, a)) {
                    return true;
                }
                current.deleteCharAt(current.length() - 1);
            } else if (a[i] < targetDigit) {
                current.append(a[i]);
                for (int j = idx + 1; j < nStr.length(); j++) {
                    current.append(a[a.length - 1]);
                }
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(getMaxNumber(23132, new int[]{2, 4, 9})); // 输出: 22999
        System.out.println(getMaxNumber(21132, new int[]{2, 4, 9})); // 输出: 9999
    }
}
