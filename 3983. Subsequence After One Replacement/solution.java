class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int withoutReplacement = 0;
        int withReplacement = -1;

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);

            int nextWithReplacement = withReplacement;

            if (withReplacement >= 0 && withReplacement < n &&
                s.charAt(withReplacement) == c) {
                nextWithReplacement = withReplacement + 1;
            }

            if (withoutReplacement < n) {
                nextWithReplacement = Math.max(
                    nextWithReplacement,
                    withoutReplacement + 1
                );
            }

            if (withoutReplacement < n &&
                s.charAt(withoutReplacement) == c) {
                withoutReplacement++;
            }

            withReplacement = nextWithReplacement;

            if (withoutReplacement == n || withReplacement == n) {
                return true;
            }
        }

        return false;
    }
}
