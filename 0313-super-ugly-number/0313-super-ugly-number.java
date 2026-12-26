class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;
        int[] ugly = new int[n];
        ugly[0] = 1;

        int[] idx = new int[k];
        long[] nextVal = new long[k];

        for (int j = 0; j < k; j++) {
            nextVal[j] = primes[j];
        }

        for (int i = 1; i < n; i++) {
            long min = nextVal[0];
            for (int j = 1; j < k; j++) {
                if (nextVal[j] < min) {
                    min = nextVal[j];
                }
            }

            ugly[i] = (int) min;
            for (int j = 0; j < k; j++) {
                if (nextVal[j] == min) {
                    idx[j]++;
                    nextVal[j] = (long) primes[j] * ugly[idx[j]];
                }
            }
        }

        return ugly[n - 1];
    }
}