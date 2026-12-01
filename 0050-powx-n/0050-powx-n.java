class Solution {
    public double myPow(double x, int n) {
        long exponent = n;
        boolean isNegative = exponent < 0;
        if (isNegative) {
            exponent = -exponent;
        }

        double result = 1.0;
        double currentProduct = x;

        while (exponent > 0) {
            if ((exponent % 2) == 1) {
                result *= currentProduct;
            }
            currentProduct *= currentProduct;
            exponent /= 2;
        }

        return isNegative ? 1.0 / result : result;
    }
}