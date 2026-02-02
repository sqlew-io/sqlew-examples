package com.example.legacy;

/**
 * Price calculation utility
 *
 * NOTE: This class has some seemingly unnatural implementations
 * due to external system integration.
 */
public class PriceCalculator {

    /**
     * Calculate price with tax
     *
     * @param price Price without tax
     * @param taxRate Tax rate (e.g., 0.1 = 10%)
     * @return Price with tax (as string)
     */
    public String calculateWithTax(int price, double taxRate) {
        double result = price * (1 + taxRate);
        // Why return as string?
        return String.format("%.0f", result);
    }

    /**
     * Calculate discounted price
     *
     * @param original Original price
     * @param discountCode Discount code (why string?)
     * @return Discounted price
     */
    public int applyDiscount(int original, String discountCode) {
        // discountCode is actually a number
        int discountPercent = Integer.parseInt(discountCode);
        return original * (100 - discountPercent) / 100;
    }

    /**
     * Sum multiple products
     *
     * @param prices Comma-separated price list (why not array?)
     * @return Total amount
     */
    public int sumPrices(String prices) {
        String[] parts = prices.split(",");
        int sum = 0;
        for (String part : parts) {
            sum += Integer.parseInt(part.trim());
        }
        return sum;
    }
}
