class Solution {
    public int countCommas(int n) {
        long ans = 0;

        if (n >= 1000) {
            ans += n - 999L;
        }

        if (n >= 1_000_000) {
            ans += n - 999_999L;
        }

        if (n >= 1_000_000_000) {
            ans += n - 999_999_999L;
        }

        return (int) ans;
    }
}
