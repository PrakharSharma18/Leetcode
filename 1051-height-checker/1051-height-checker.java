class Solution {
    public int heightChecker(int[] heights) {
        int n = heights.length;
        int mismatchCount = 0;

        for (int i = 0; i < n; i++) {
            int smallerCount = 0;
            int equalCount = 0;

            for (int j = 0; j < n; j++) {
                if (heights[j] < heights[i]) {
                    smallerCount++;
                } else if (heights[j] == heights[i]) {
                    equalCount++;
                }
            }

            if (i < smallerCount || i >= smallerCount + equalCount) {
                mismatchCount++;
            }
        }

        return mismatchCount;
    }
}
