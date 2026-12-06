class Solution {
    public int alternateDigitSum(int n) {
        String str = String.valueOf(n);

        int sum = 0;
        int sign = 1;

        for (int i = 0; i < str.length(); i++) {

            int digit = str.charAt(i) - '0';

            sum += digit * sign;

            sign *= -1;
        }

        return sum;
    }
}