class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long[] sum = {0};
        long[] ans = {0};

        IntStream.range(0, s.length()).forEach(i -> {

            int c = s.charAt(i) - 'a';

            sum[0] += i - last[c];
            ans[0] += sum[0];

            last[c] = i;
        });

        return ans[0];
    }
}
