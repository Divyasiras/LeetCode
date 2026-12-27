
class Solution {
    public int longestValidParentheses(String s) {

        int[] stack = new int[s.length() + 1];
        int top = -1;
        int maxLength = 0;

        // Step 1: Push initial index
        stack[++top] = -1;

        // Step 2: Traverse the string
        for(int i = 0; i < s.length(); i++) {

            if(s.charAt(i) == '(') {
                stack[++top] = i;
            }
            else {
                top--;

                // Step 3: Check if stack is empty
                if(top == -1) {
                    stack[++top] = i;
                }
                else {
                    // Step 4: Calculate valid parentheses length
                    int length = i - stack[top];
                    maxLength = Math.max(maxLength, length);
                }
            }
        }

        // Step 5: Return maximum length
        return maxLength;
    }
}
