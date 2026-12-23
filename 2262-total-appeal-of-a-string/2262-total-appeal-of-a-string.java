class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        long total = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            total += (long)(i - lastSeen[ch]) * (n - i);
            lastSeen[ch] = i;
        }
        return total;
    }
}