package stock;

public interface stockcalculation {
    
    double calculateVAT(double turnoverAmount);

    double calculateMarkupProfit(double buyingPrice, double sellingPrice, int quantity);

    double calculateTotalStockValue(int quantity, double sellingPrice);

    double calculateRestockingFee(double buyingPrice);
}