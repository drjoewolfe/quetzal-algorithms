package org.jwolfe.quetzal.algorithms.lc;

import java.util.Stack;

public class ResultingStringAfterAdjacentRemovals {
    class Solution {
        public String resultingString(String s) {
            if (s == null || s.length() < 2) {
                return s;
            }

            int n = s.length();

            Stack<Character> stack = new Stack<>();
            stack.push(s.charAt(0));

            for (int i = 1; i < n; i++) {
                char c = s.charAt(i);

                if (!stack.isEmpty()) {
                    char pc = stack.peek();
                    if (pc == c + 1 || pc == c - 1 || (pc == 'z' && c == 'a') || (pc == 'a' && c == 'z')) {
                        stack.pop();
                    } else {
                        stack.push(c);
                    }
                } else {
                    stack.push(c);
                }
            }

            StringBuilder builder = new StringBuilder();
            while (!stack.isEmpty()) {
                builder.append(stack.pop());
            }

            return builder.reverse().toString();
        }
    }
}

//    3561. Resulting String After Adjacent Removals
//    Medium
//    You are given a string s consisting of lowercase English letters.
//
//    You must repeatedly perform the following operation while the string s has at least two consecutive characters:
//
//    Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
//    Shift the remaining characters to the left to fill the gap.
//    Return the resulting string after no more operations can be performed.
//
//    Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
//
//
//
//    Example 1:
//
//    Input: s = "abc"
//
//    Output: "c"
//
//    Explanation:
//
//    Remove "ab" from the string, leaving "c" as the remaining string.
//    No further operations are possible. Thus, the resulting string after all possible removals is "c".
//    Example 2:
//
//    Input: s = "adcb"
//
//    Output: ""
//
//    Explanation:
//
//    Remove "dc" from the string, leaving "ab" as the remaining string.
//    Remove "ab" from the string, leaving "" as the remaining string.
//    No further operations are possible. Thus, the resulting string after all possible removals is "".
//    Example 3:
//
//    Input: s = "zadb"
//
//    Output: "db"
//
//    Explanation:
//
//    Remove "za" from the string, leaving "db" as the remaining string.
//    No further operations are possible. Thus, the resulting string after all possible removals is "db".
//
//
//    Constraints:
//
//    1 <= s.length <= 105
//    s consists only of lowercase English letters.
