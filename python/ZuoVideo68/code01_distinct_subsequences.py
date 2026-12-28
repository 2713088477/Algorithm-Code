# 测试链接: https://leetcode.cn/problems/distinct-subsequences/
class code01_distinct_subsequences:
    def __init__(self):
        pass

    # 暴力递归
    def numDistinct1(self, s: str, t: str) -> int:
        return self.f1(s, len(s), t, len(t))

    def f1(self, s: str, sLen: int, t: str, tLen: int) -> int:
        # base_case
        if sLen == 0 and tLen == 0:
            return 1
        if sLen == 0:
            return 0
        if tLen == 0:
            return 1

        ans = self.f1(s, sLen - 1, t, tLen)
        if s[sLen - 1] == t[tLen - 1]:
            ans += self.f1(s, sLen - 1, t, tLen - 1)
        return ans

    # 从底到顶的动态规划
    def numDistinct2(self, s: str, t: str) -> int:
        dp = [[0] * (len(t) + 1) for _ in range(len(s) + 1)]
        # 初始化
        for i in range(len(s) + 1):
            dp[i][0] = 1
        # 填表
        for i in range(1, len(s) + 1):
            for j in range(1, len(t) + 1):
                dp[i][j] = dp[i - 1][j] + (
                    dp[i - 1][j - 1] if s[i - 1] == t[j - 1] else 0
                )
        return dp[len(s)][len(t)]

    # 从低到顶的动态规划 + 空间压缩
    def numDistinct3(self, s: str, t: str) -> int:
        dp = [0 * (len(t) + 1)]
        # 初始化
        dp[0] = 1
        # 填表
        for i in range(1, len(s) + 1):
            for j in range(len(t), 0, -1):
                if s[i - 1] == t[j - 1]:
                    dp[j] += dp[j - 1]  # TODO: 这里报错
        return dp[len(t)]
