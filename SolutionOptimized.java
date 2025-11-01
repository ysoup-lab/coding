/**
 * Problem: Construct the largest number not exceeding N using given digits
 *
 * Description:
 * Given a positive integer N and a set of available digits A (consisting of distinct digits,
 * e.g., [2, 4, 9]), construct the largest possible integer that does not exceed N using
 * any combination of digits from A (digits can be repeated). If it's not possible to
 * construct a number with the same number of digits as N, consider constructing the
 * largest possible number with one fewer digit.
 *
 * Input:
 * - Integer n: Target upper limit
 * - Integer array a: Available digits (elements are 0-9, distinct)
 *
 * Output:
 * An integer representing the largest constructible number not exceeding N.
 *
 * Examples:
 * Example 1:
 * Input: n = 23132, a = [2, 4, 9]
 * Output: 22999
 * Explanation:
 * - The first digit of 23132 is 2, which is in the set
 * - The second digit 3 is not in the set, choose the largest smaller digit 2
 * - Fill the remaining digits with the largest available digit 9
 * - Result is 22999
 *
 * Example 2:
 * Input: n = 21132, a = [2, 4, 9]
 * Output: 9999
 * Explanation:
 * It's impossible to construct a 5-digit number not exceeding 21132, so construct
 * the largest 4-digit number using the available digits
 *
 * Constraints:
 * - 1 <= n <= 10^9
 * - 1 <= a.length <= 10
 * - Digits in a are distinct and in 0-9 range
 */

import java.util.Arrays;

public class SolutionOptimized {
    public static int getMaxNumber(int n, int[] a) {
        Arrays.sort(a);
        String nStr = String.valueOf(n);
        int k = nStr.length();
        char[] result = new char[k];
        int i = 0;
        boolean canUseMax = false;
        
        while (i >= 0 && i < k) {
            
            if (canUseMax) {
                // Fill remaining digits with the largest available digit
                result[i] = (char) (a[a.length - 1] + '0');
                i++;
                continue;
            }
            
            int targetDigit = nStr.charAt(i) - '0';
            int selectedIndex = -1;
            
            // Find the largest available digit not exceeding targetDigit
            for (int j = a.length - 1; j >= 0; j--) {
                if (a[j] <= targetDigit) {
                    selectedIndex = j;
                    break;
                }
            }
            
            if (selectedIndex == -1) {
                // Backtrack until we find a digit we can decrease or reach the beginning
                while (i >= 0) {
                    i--;
                    if (i < 0) {
                        // Cannot construct number with same digits, use smaller number of digits
                        break;
                    }
                    
                    // Find the largest available digit smaller than current digit
                    int currentDigit = result[i] - '0';
                    int newSelectedIndex = -1;
                    for (int j = a.length - 1; j >= 0; j--) {
                        if (a[j] < currentDigit) {
                            newSelectedIndex = j;
                            break;
                        }
                    }
                    
                    if (newSelectedIndex != -1) {
                        // Update current digit
                        result[i] = (char) (a[newSelectedIndex] + '0');
                        // Remaining digits can use max
                        canUseMax = true;
                        i++;
                        break;
                    }
                }
            } else {
                // Select current digit
                result[i] = (char) (a[selectedIndex] + '0');
                // If selected digit is smaller than target, remaining can use max
                if (a[selectedIndex] < targetDigit) {
                    canUseMax = true;
                }
                i++;
            }
        }
        
        if (i == k) {
            // Successfully constructed number with same digits
            return Integer.parseInt(new String(result));
        } else {
            // Construct largest number with one fewer digit
            if (k == 1) {
                // If N is single digit and cannot construct, return -1
                return -1;
            }
            StringBuilder fallback = new StringBuilder();
            for (int j = 0; j < k - 1; j++) {
                fallback.append(a[a.length - 1]);
            }
            return Integer.parseInt(fallback.toString());
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println("Starting tests...");
            
            // Test 1
            long startTime1 = System.currentTimeMillis();
            int result1 = getMaxNumber(23132, new int[]{2, 4, 9});
            long endTime1 = System.currentTimeMillis();
            System.out.println("Test 1 completed in " + (endTime1 - startTime1) + "ms");
            System.out.println("Test 1 result: " + result1 + " (Expected: 22999)");
            
            // Test 2
            System.out.println("Starting Test 2...");
            long startTime2 = System.currentTimeMillis();
            int result2 = getMaxNumber(21132, new int[]{2, 4, 9});
            long endTime2 = System.currentTimeMillis();
            System.out.println("Test 2 completed in " + (endTime2 - startTime2) + "ms");
            System.out.println("Test 2 result: " + result2 + " (Expected: 9999)");
            
            // Test 3
            System.out.println("Starting Test 3...");
            long startTime3 = System.currentTimeMillis();
            int result3 = getMaxNumber(5, new int[]{3, 4});
            long endTime3 = System.currentTimeMillis();
            System.out.println("Test 3 completed in " + (endTime3 - startTime3) + "ms");
            System.out.println("Test 3 result: " + result3 + " (Expected: 4)");
            
            // Test 4
            System.out.println("Starting Test 4...");
            long startTime4 = System.currentTimeMillis();
            int result4 = getMaxNumber(100, new int[]{1, 2, 3});
            long endTime4 = System.currentTimeMillis();
            System.out.println("Test 4 completed in " + (endTime4 - startTime4) + "ms");
            System.out.println("Test 4 result: " + result4 + " (Expected: 33)");
            
            System.out.println("All tests completed.");
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
            System.out.println("Program terminated due to error.");
        } catch (Throwable t) {
            System.err.println("A fatal error occurred: " + t.getMessage());
            t.printStackTrace();
            System.out.println("Program terminated due to fatal error.");
        }
    }
}