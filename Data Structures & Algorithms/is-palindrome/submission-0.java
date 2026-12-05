class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        char[] charArray = s.toCharArray();

        while (i <= j) {
            if (!Character.isLetterOrDigit(charArray[i])) {
                i++;
            } else if (!Character.isLetterOrDigit(charArray[j])) {
                j--;
            } else {
                if (Character.toLowerCase(charArray[i]) != Character.toLowerCase(charArray[j])) {
                    return false;
                }
                i++;
                j--;
            }
        }
        return true;
    }
}
