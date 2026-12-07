class Solution {
    public int climbStairs(int n) {
        if (n == 0 || n == 1)
            return 1;
        int p_1 = 1;
        int p_2 = 1;
        for (int i = 2; i <= n; i++) {
            int temp = p_1 + p_2;
            p_1 = p_2;
            p_2 = temp;
        }
        return p_2;
    }
}