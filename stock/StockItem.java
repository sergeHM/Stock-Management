package stock;

public class StockItem {
    private String itemCode;
    private String itemName;
    private String category;
    private int quantity;
    private double buyingPrice;
    private double sellingPrice;
    private double turnoverAmount;

    public StockItem(String itemCode, String itemName, String category, int quantity, double buyingPrice, double sellingPrice) {
        setItemCode(itemCode);
        setItemName(itemName);
        setCategory(category);
        setQuantity(quantity);
        setBuyingPrice(buyingPrice);
        setSellingPrice(sellingPrice);
        
        this.turnoverAmount = this.sellingPrice * this.quantity;
    }

    
    private void validateItemCode(String code) {
        if (code == null || !code.matches("[A-Za-z0-9]{4,10}")) {
            throw new IllegalArgumentException("Item code must be alphanumeric and 4-10 characters long");
        }
    }

    private void validateNonEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be empty");
        }
    }

    private void validatePositiveDouble(double v, String fieldName) {
        if (v <= 0) throw new IllegalArgumentException(fieldName + " must be positive");
    }

    private void validatePositiveInt(int v, String fieldName) {
        if (v <= 0) throw new IllegalArgumentException(fieldName + " must be a positive integer");
    }

    
    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        validateItemCode(itemCode);
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        validateNonEmpty(itemName, "Item name");
        this.itemName = itemName.trim();
    }

    public String getCategory() {
        return category;
    }

               public void setCategory(String category) {
        validateNonEmpty(category, "Category");
        this.category = category.trim();
    }



                 public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        validatePositiveInt(quantity, "Quantity");
        this.quantity = quantity;
        
        this.turnoverAmount = this.sellingPrice * this.quantity;
    }

    public double getBuyingPrice() {
        return buyingPrice;
    }

    public void setBuyingPrice(double buyingPrice) {
        validatePositiveDouble(buyingPrice, "Buying price");
        this.buyingPrice = buyingPrice;
    }

             public double getSellingPrice() {
        return sellingPrice;
    }

                 public void setSellingPrice(double sellingPrice) {
        validatePositiveDouble(sellingPrice, "Selling price");
        if (this.buyingPrice > 0 && sellingPrice < this.buyingPrice) {
            throw new IllegalArgumentException("Selling price must not be lower than buying price");
        }
        this.sellingPrice = sellingPrice;
        this.turnoverAmount = this.sellingPrice * this.quantity;
    }

    public double getTurnoverAmount() {
        return turnoverAmount;
    }

    public void setTurnoverAmount(double turnoverAmount) {
        validatePositiveDouble(turnoverAmount, "Turnover amount");
        this.turnoverAmount = turnoverAmount;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) / Category: %s | Qty: %d | Buy: %.2f | Sell: %.2f | Turnover: %.2f",
                itemCode, itemName, category, quantity, buyingPrice, sellingPrice, turnoverAmount);
    }

}
