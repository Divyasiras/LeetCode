class Solution {
    public String countAndSay(int n) {

        // Step 1: Initialize the sequence
        String result = "1";

        // Step 2: Generate the sequence iteratively
        for (int i = 1; i < n; i++) {

            StringBuilder sb = new StringBuilder();

            int count = 1;

            // Step 3: Traverse the current string
            for (int j = 1; j < result.length(); j++) {

                // Step 4: Count consecutive identical characters
                if (result.charAt(j) == result.charAt(j - 1)) {
                    count++;
                }
                else {

                    // Step 5: Append count and character
                    sb.append(count);
                    sb.append(result.charAt(j - 1));

                    count = 1;
                }
            }

            // Step 6: Append the last group
            sb.append(count);
            sb.append(result.charAt(result.length() - 1));

            // Step 7: Update the sequence
            result = sb.toString();
        }

        // Step 8: Return the nth sequence
        return result;
    }
}
