class Solution {
    public String replaceDigits(String s) {
        char[] a = s.toCharArray();

        for (int i = 0; i < a.length; i++) {
            if (i % 2 != 0) {
                a[i] = (char) (a[i - 1] + (a[i] - '0'));
            }
        }

        return new String(a);

    }
}