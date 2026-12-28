package ZuoVideo68;

//测试链接：https://leetcode.cn/problems/distinct-subsequences/
public class Code01_DistinctSubsequences {

    public static void main(String[] args) {
        String s = "rabbbit";
        String t = "rabbit";
        System.out.println(numDistinct1(s, t));
        System.out.println(numDistinct2(s, t));
    }

    // 暴力递归
    public static int numDistinct1(String s, String t) {
        return f1(s, s.length(), t, t.length());
    }

    public static int f1(String s, int sLen, String t, int tLen) {
        // base_case
        if (sLen == 0 && tLen == 0) {
            return 1;
        }
        if (sLen == 0) {
            return 0;
        }
        if (tLen == 0) {
            return 1;
        }

        int ans = f1(s, sLen - 1, t, tLen);
        if (s.charAt(sLen - 1) == t.charAt(tLen - 1)) {
            ans += f1(s, sLen - 1, t, tLen - 1);
        }
        return ans;
    }

    // 从低到顶的动态规划
    public static int numDistinct2(String s, String t) {
        int sLen = s.length(), tLen = t.length();
        int[][] dp = new int[sLen + 1][tLen + 1];
        // 初始化
        for (int i = 0; i <= sLen; i++) {
            dp[i][0] = 1;
        }
        // 填表
        for (int i = 1; i <= sLen; i++) {
            for (int j = 1; j <= tLen; j++) {
                dp[i][j] = dp[i - 1][j] + (s.charAt(i - 1) == t.charAt(j - 1) ? dp[i - 1][j - 1] : 0);

            }
        }
        return dp[sLen][tLen];
    }

    // 从低到顶的动态规划+空间压缩
    public static int numDistinct3(String s, String t) {
        int sLen = s.length(), tLen = t.length();
        int[] dp = new int[tLen + 1];
        // 初始化
        dp[0] = 1;
        // 填表(从上往下，从右往左遍历)
        for (int i = 1; i <= sLen; i++) {
            for (int j = tLen; j > 0; j--) {
                // 这里省略了一行
                // dp[j] = dp[j] 此刻dp[j],还没更新，表示上一行的数据
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[tLen];
    }

}
