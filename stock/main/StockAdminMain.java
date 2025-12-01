package stock.main;

import java.util.Scanner;
import stock.StockItem;
import stock.StockcalCulationImplementation;

     public class StockAdminMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

                   System.out.println("=== Stock Admin - Add new item ===");

        String itemCode;
        while (true) {
            System.out.print("Enter item code (4-10 alphanumeric): ");
            itemCode = sc.nextLine().trim();
            if (itemCode.matches("[A-Za-z0-9]{4,10}")) break;
            System.out.println("Invalid code. Item code must be alphanumeric and 4-10 characters long.");
        }

        String itemName;
        while (true) {
            System.out.print("Enter item name: ");
            itemName = sc.nextLine().trim();
            if (!itemName.isEmpty()) break;
            System.out.println("Item name cannot be empty.");
        }

                  String category;
        while (true) {
            System.out.print("Enter category: ");
            category = sc.nextLine().trim();
            if (!category.isEmpty()) break;
            System.out.println("Category cannot be empty.");
        }

                int quantity;
        while (true) {
            System.out.print("Enter quantity (positive integer): ");
            try {
                String qLine = sc.nextLine().trim();
                quantity = Integer.parseInt(qLine);
                if (quantity > 0) break;
            } catch (NumberFormatException nfe) {
            }
            System.out.println("Quantity must be a positive integer.");
        }

                    double buyingPrice;
        while (true) {
            System.out.print("Enter buying price (positive number): ");
            try {
            String bLine = sc.nextLine().trim();
                buyingPrice = Double.parseDouble(bLine);
                if (buyingPrice > 0) break;
            } catch (NumberFormatException nfe) {
            }
            System.out.println("Buying price must be a positive number.");
        }

        double sellingPrice;
        while (true) {
            System.out.print("Enter selling price (>= buying price): ");
            try {
                String sLine = sc.nextLine().trim();
                sellingPrice = Double.parseDouble(sLine);
                if (sellingPrice > 0 && sellingPrice >= buyingPrice) break;
            } catch (NumberFormatException nfe) {
            }
            System.out.println("Selling price must be a positive number and not lower than buying price.");
        }

        
        StockItem item = new StockItem(itemCode, itemName, category, quantity, buyingPrice, sellingPrice);

        
        StockcalCulationImplementation calc = new StockcalCulationImplementation();

        double turnover = item.getTurnoverAmount();
        double vat = calc.calculateVAT(turnover);
        double markupProfit = calc.calculateMarkupProfit(buyingPrice, sellingPrice, quantity);
        double stockValue = calc.calculateTotalStockValue(quantity, sellingPrice);
        double restockFeePerUnit = calc.calculateRestockingFee(buyingPrice);
        double restockFeeTotal = restockFeePerUnit * quantity;
        double remainingAfterVAT = round(turnover - vat);

        
        System.out.println();
        System.out.println("========================================");
        System.out.println("Stock Item Summary Report");
        System.out.println("----------------------------------------");
        System.out.printf("Item code: %s\n", item.getItemCode());
        System.out.printf("Item name: %s\n", item.getItemName());
        System.out.printf("Category : %s\n", item.getCategory());
        System.out.printf("Quantity : %d\n", item.getQuantity());
        System.out.printf("Buying   : %.2f\n", item.getBuyingPrice());
        System.out.printf("Selling  : %.2f\n", item.getSellingPrice());
        System.out.println("----------------------------------------");
        System.out.printf("Turnover (Qty * Selling) : %.2f\n", turnover);
        System.out.printf("VAT @18%%                  : %.2f\n", vat);
        System.out.printf("Remaining after VAT       : %.2f\n", remainingAfterVAT);
        System.out.printf("Markup Profit (total)     : %.2f\n", markupProfit);
        System.out.printf("Stock Value (total)       : %.2f\n", stockValue);
        System.out.printf("Restock Fee (per unit)    : %.2f\n", restockFeePerUnit);
        System.out.printf("Restock Fee (total)       : %.2f\n", restockFeeTotal);
        System.out.println("========================================");

        sc.close();
    }

    private static double round(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
