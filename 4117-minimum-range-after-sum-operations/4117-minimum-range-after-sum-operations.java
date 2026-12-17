class Solution {
    public int minRange(int a, int b, int c) {

        int min = Math.min(a, Math.min(b, c));
        int max = Math.max(a, Math.max(b, c));

        if (min + (a + b + c - min - max) <= max) {
            return a + b + c - min - max;
        }

        return max - min;
    }
}