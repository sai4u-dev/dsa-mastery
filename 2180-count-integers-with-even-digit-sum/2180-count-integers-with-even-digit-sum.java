class Solution {
    public int countEven(int num) {
        int res = 0;

        for (int i = 1; i <= num; i++) {
            int cv = i;
            int sum = 0;

            while (cv > 0) {
                sum += cv % 10; 
                cv /= 10; 
            }

            if (sum % 2 == 0) res++;
        }
        return res;
    }
}