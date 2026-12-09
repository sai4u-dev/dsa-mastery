class Solution {
    public int numberOfSteps(int num) {
        int n_s = 0;

        while (num > 0) {
            if (num % 2 == 0) {
                num = Math.round(num / 2);
                n_s++;
            } else {
                num = num - 1;
                n_s++;
            }
        }
        return n_s;
    }
}