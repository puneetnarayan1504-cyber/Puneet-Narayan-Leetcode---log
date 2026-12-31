class Solution {
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;
        int maxMask = 1 << n;
        int[] validSeats = new int[m];
        for (int i = 0; i < m; i++) {
            int mask = 0;
            for (int j = 0; j < n; j++) {
                if (seats[i][j] == '.') {
                    mask |= (1 << j);
                }
            }
            validSeats[i] = mask;
        }

        int[][] dp = new int[m][maxMask];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        for (int mask = 0; mask < maxMask; mask++) {
            if ((mask & validSeats[0]) == mask && (mask & (mask >> 1)) == 0) {
                dp[0][mask] = Integer.bitCount(mask);
            }
        }
        for (int i = 1; i < m; i++) {
            for (int mask = 0; mask < maxMask; mask++) {
                if ((mask & validSeats[i]) != mask || (mask & (mask >> 1)) != 0) {
                    continue;
                }

                int studentsInRow = Integer.bitCount(mask);
                for (int prevMask = 0; prevMask < maxMask; prevMask++) {
                    if (dp[i - 1][prevMask] == -1) {
                        continue;
                    }
                    if ((mask & (prevMask >> 1)) == 0 && (mask & (prevMask << 1)) == 0) {
                        dp[i][mask] = Math.max(dp[i][mask], dp[i - 1][prevMask] + studentsInRow);
                    }
                }
            }
        }

        
        int maxStudents = 0;
        for (int count : dp[m - 1]) {
            maxStudents = Math.max(maxStudents, count);
        }
        return maxStudents;
    }
}