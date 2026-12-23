class Solution {
    public int findJudge(int n, int[][] trust) {
        for (int person = 1; person <= n; person++) {
            boolean trustsSomeone = false;
            int trustedByCount = 0;

            for (int j = 0; j < trust.length; j++) {
                int truster = trust[j][0];
                int trusted = trust[j][1];

                if (truster == person) {
                    trustsSomeone = true;
                    break;
                }

                if (trusted == person) {
                    trustedByCount++;
                }
            }

            if (!trustsSomeone && trustedByCount == n - 1) {
                return person;
            }
        }

        return -1;
    }
}
