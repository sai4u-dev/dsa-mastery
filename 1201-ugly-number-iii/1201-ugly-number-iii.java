class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), bc = lcm(b, c), ca = lcm(c, a);
        long abc = lcm(ab, c);

        long l = 1, r = 2_000_000_000L;

        while (l < r) {
            long m = l + (r - l) / 2;

            long cnt = m / a + m / b + m / c
                    - m / ab - m / bc - m / ca
                    + m / abc;

            if (cnt >= n)
                r = m;
            else
                l = m + 1;
        }

        return (int) l;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}
