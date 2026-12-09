class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        allowed = {}

        for old, new in mappings:
            allowed.setdefault(old, set()).add(new)

        m, n = len(sub), len(s)

        for i in range(n - m + 1):
            for j in range(m):
                if sub[j] != s[i + j] and s[i + j] not in allowed.get(sub[j], set()):
                    break
            else:
                return True

        return False
