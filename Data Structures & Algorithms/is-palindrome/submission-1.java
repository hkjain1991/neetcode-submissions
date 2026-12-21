class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;

        String lowercase = s.toLowerCase();

        while (start < end) {

            int tempSt = lowercase.charAt(start);
            int endSt = lowercase.charAt(end);

            // Skip non-alphanumeric characters
            if (!Character.isLetterOrDigit(tempSt)) {
                start++;
            }
            else if (!Character.isLetterOrDigit(endSt)) {
                end--;
            }
            else {
                if (tempSt == endSt) {
                    start++;
                    end--;
                } else {
                    return false;
                }
            }
        }

        return true;
    }
}
