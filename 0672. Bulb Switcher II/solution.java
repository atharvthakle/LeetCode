class Solution {
    public int flipLights(int n, int presses) {
        Set<String> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            StringBuilder state = new StringBuilder();

            for (int i = 1; i <= Math.min(n, 6); i++) {
                int bulb = 1;

                if ((mask & 1) != 0) bulb ^= 1;
                if ((mask & 2) != 0 && i % 2 == 0) bulb ^= 1;
                if ((mask & 4) != 0 && i % 2 == 1) bulb ^= 1;
                if ((mask & 8) != 0 && (i - 1) % 3 == 0) bulb ^= 1;

                state.append(bulb);
            }

            states.add(state.toString());
        }

        return states.size();
    }
}
