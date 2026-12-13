package org.jwolfe.quetzal.algorithms.lc;

public class ReplaceAllDigitsWithCharacters {
    class Solution {
        public String replaceDigits(String s) {
            if (s == null || s.length() < 2) {
                return s;
            }

            int n = s.length();
            StringBuilder builder = new StringBuilder();

            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) {
                    // Even Index
                    builder.append(s.charAt(i));
                } else {
                    // Odd Index
                    char c = s.charAt(i - 1);
                    int x = s.charAt(i) - '0';

                    char sc = (char) (c + x);
                    builder.append(sc);
                }
            }

            return builder.toString();
        }
    }

    class Solution_Correct_1 {
        public String replaceDigits(String s) {
            if (s == null || s.length() == 0) {
                return s;
            }

            int n = s.length();

            StringBuilder builder = new StringBuilder();
            for (int i = 1; i < n; i += 2) {
                char c = s.charAt(i - 1);
                int x = s.charAt(i) - '0';

                builder.append(c);
                builder.append((char) (c + x));
            }

            if (n % 2 != 0) {
                builder.append(s.charAt(n - 1));
            }

            return builder.toString();
        }
    }

// "a1c1e1"
}

//    1844. Replace All Digits with Characters
//    Easy
//    You are given a 0-indexed string s that has lowercase English letters in its even indices and digits in its odd indices.
//
//    There is a function shift(c, x), where c is a character and x is a digit, that returns the xth character after c.
//
//    For example, shift('a', 5) = 'f' and shift('x', 0) = 'x'.
//    For every odd index i, you want to replace the digit s[i] with shift(s[i-1], s[i]).
//
//    Return s after replacing all digits. It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.
//
//
//
//    Example 1:
//
//    Input: s = "a1c1e1"
//    Output: "abcdef"
//    Explanation: The digits are replaced as follows:
//    - s[1] -> shift('a',1) = 'b'
//    - s[3] -> shift('c',1) = 'd'
//    - s[5] -> shift('e',1) = 'f'
//    Example 2:
//
//    Input: s = "a1b2c3d4e"
//    Output: "abbdcfdhe"
//    Explanation: The digits are replaced as follows:
//    - s[1] -> shift('a',1) = 'b'
//    - s[3] -> shift('b',2) = 'd'
//    - s[5] -> shift('c',3) = 'f'
//    - s[7] -> shift('d',4) = 'h'
//
//
//    Constraints:
//
//    1 <= s.length <= 100
//    s consists only of lowercase English letters and digits.
//    shift(s[i-1], s[i]) <= 'z' for all odd indices i.