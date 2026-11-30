class Solution {
    public int divide(int dividend, int divisor) {
        // Handle the single overflow case: -2^31 / -1 = 2^31 (exceeds Integer.MAX_VALUE)
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Determine if the final result should be negative
        boolean isNegative = (dividend < 0) ^ (divisor < 0);

        // Convert both numbers to negative to avoid overflow issues with Integer.MIN_VALUE
        int negDividend = dividend > 0 ? -dividend : dividend;
        int negDivisor = divisor > 0 ? -divisor : divisor;

        int quotient = 0;
        int halfMin = Integer.MIN_VALUE >> 1; // -1073741824 (prevents overflow when doubling)

        while (negDividend <= negDivisor) {
            int currentDivisor = negDivisor;
            int multiple = 1;

            // Double the divisor using left bit-shift until it's just larger than negDividend
            while (currentDivisor >= halfMin && negDividend <= (currentDivisor << 1)) {
                currentDivisor <<= 1;
                multiple <<= 1;
            }

            negDividend -= currentDivisor;
            quotient += multiple;
        }

        return isNegative ? -quotient : quotient;
    }
}