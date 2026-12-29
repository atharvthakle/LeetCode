class Solution:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        prereq = [0] * n

        for u, v in edges:
            prereq[v] |= 1 << u

        size = 1 << n
        dp = [-1] * size
        dp[0] = 0

        for mask in range(size):
            if dp[mask] == -1:
                continue

            pos = mask.bit_count() + 1

            for i in range(n):
                bit = 1 << i

                if not (mask & bit) and (prereq[i] & mask) == prereq[i]:
                    new_mask = mask | bit
                    profit = dp[mask] + score[i] * pos

                    dp[new_mask] = max(dp[new_mask], profit)

        return dp[-1]
