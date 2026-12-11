class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int i0 = 0; 
        int i1 = 0; 
        for (int j = 0; j < t.length(); j++) {
            char c = t.charAt(j);
            if (i1 < n) {
                if (s.charAt(i1) == c) {
                    i1++;
                } else if (i1 == i0) {
                    i1++;
                }
            }
            if (i0 < n && s.charAt(i0) == c) {
                i0++;
            }
        }
        return i1 == n;
    }
}
