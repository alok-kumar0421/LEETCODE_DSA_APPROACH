
class Solution {

    int[][] dp;

    public int solve(String s1, String s2, int i, int j) {

        if (i == s1.length()) {
            return s2.length() - j;
        }

        if (j == s2.length()) {
            return s1.length() - i;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] =
                1 + solve(s1, s2, i + 1, j + 1);
        }

        return dp[i][j] = 1 + Math.min(
            solve(s1, s2, i + 1, j),
            solve(s1, s2, i, j + 1)
        );
    }

    public String shortestCommonSupersequence(String str1, String str2) {

        int n = str1.length();
        int m = str2.length();

        dp = new int[n + 1][m + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        solve(str1, str2, 0, 0);

        StringBuilder ans = new StringBuilder();

        int i = 0, j = 0;

        while (i < n && j < m) {

            if (str1.charAt(i) == str2.charAt(j)) {
                ans.append(str1.charAt(i));
                i++;
                j++;
            }

            else if (solve(str1, str2, i + 1, j) <=
                     solve(str1, str2, i, j + 1)) {

                ans.append(str1.charAt(i));
                i++;
            }

            else {
                ans.append(str2.charAt(j));
                j++;
            }
        }

        ans.append(str1.substring(i));
        ans.append(str2.substring(j));

        return ans.toString();
    }
}
