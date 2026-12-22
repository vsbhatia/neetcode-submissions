class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        char[] chars = s.toLowerCase().toCharArray();
        while (left < right) {
            while (!isAN(chars[left]) && left < s.length() - 1) {
                left++;
                if (left == s.length() - 1) {
                    return true;
                }
            }
            while(!isAN(chars[right])) {
                right--;
                if (right == 0) {
                    return true;
                }
            }
//            System.out.println("comparing: ("+ chars[left]+", "+ chars[right]+")");
            if (chars[left] != chars[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
     }

    private boolean isAN(char c) {
        return (c >= 48 && c <= 57) || (c >= 'a' && c <= 'z');
    }
}
