class Solution {
    public int minCut(String s) {
        int n = s.length();
        int[] cuts = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            cuts[i] = i - 1;
        }
        
        for (int center = 0; center < n; center++) {
            expand(s, center, center, cuts);
            expand(s, center, center + 1, cuts);
        }
        
        return cuts[n];
    }
    
    private void expand(String s, int left, int right, int[] cuts) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            cuts[right + 1] = Math.min(cuts[right + 1], cuts[left] + 1);
            left--;
            right++;
        }
    }
}