class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        char[] sa = s.toCharArray();
        char[] ta = t.toCharArray();
        int n = sa.length;
        int m = ta.length;
        int[] lIndex = new int[m];
        int[] rIndex = new int[m];
        int sI = 0;
        for (int i = 0; i < m; i++) {
            lIndex[i] = sI;
            if (sI < n && sa[sI] == ta[i]) {
                sI++;
            }
        }
        sI = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            rIndex[i] = n - 1 - sI;

            if (sI >= 0 && sa[sI] == ta[i]) {
                sI--;
            }
        }
        for (int i = 0; i < m; i++) {
            if (rIndex[i] + lIndex[i] >= n - 1) {
                return true;
            }
        }
        return false;
    }
}