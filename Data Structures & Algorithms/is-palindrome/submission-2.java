class Solution {
    public boolean isPalindrome(String s) {
        if (s.length() == 1) {
            return true;
        }

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            char leftC = s.charAt(left);
            char rightC = s.charAt(right);

            if (Character.isWhitespace(leftC) || !Character.isLetterOrDigit(leftC)) {
                left++;
                continue;
            }
            if (Character.isWhitespace(rightC) || !Character.isLetterOrDigit(rightC)) {
                right--;
                continue;
            }

            if (Character.toLowerCase(leftC) != Character.toLowerCase(rightC)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
