
class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            ans += (long) (i - last[ch]) * (s.length() - i);

            last[ch] = i;
        }

        return ans;
    }
}
