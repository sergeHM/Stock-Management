package stock;

public class StockcalCulationImplementation implements stockcalculation {

    private static final double VAT_RATE = 0.18;
    private static final double RESTOCK_FEE_RATE = 0.05;

    @Override
    public double calculateVAT(double turnoverAmount) {
        if (turnoverAmount < 0) throw new IllegalArgumentException("Turnover amount cannot be negative");
        return round(turnoverAmount * VAT_RATE);
    }

    @Override
    public double calculateMarkupProfit(double buyingPrice, double sellingPrice, int quantity) {
        if (buyingPrice < 0 || sellingPrice < 0 || quantity < 0) throw new IllegalArgumentException("Prices and quantity must be non-negative");
        return round((sellingPrice - buyingPrice) * quantity);
    }

    @Override
    public double calculateTotalStockValue(int quantity, double sellingPrice) {
        if (quantity < 0 || sellingPrice < 0) throw new IllegalArgumentException("Quantity and selling price must be non-negative");
        return round(quantity * sellingPrice);
    }

    @Override
    public double calculateRestockingFee(double buyingPrice) {
        if (buyingPrice < 0) throw new IllegalArgumentException("Buying price must be non-negative");
        return round(buyingPrice * RESTOCK_FEE_RATE);
    }

    private double round(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
