package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainApp {
    public static void main(String[] args) {

        final double VAT_RATE = 0.15;
        final int MAX_CART_ITEMS = 5;
        final double VALUE_LIMIT = 5000.00;

        String[] productNames = {"Laptop", "Phone", "Fridge", "Speaker", "Monitor"};
        double[] itemPrices = {500.00, 2500.00, 1000.00, 500.00, 500.00};
        int[] quantity = {1, 2, -1, 1, 1};

        boolean isCashierOpen = true;
        boolean isVip = false;
        String loyaltyCode = "vip-8842-za";
        int paymentMethod = 2;

        String cleanCode = null;
        if (!isCashierOpen) {
            System.out.println("Warning: terminal is offline, stopping the process");
            return;
        } else if (loyaltyCode == null || loyaltyCode.isBlank()) {
            System.out.println("Error: Loyalty code is blank, stopping the process");
            return;
        } else {
            cleanCode = loyaltyCode.trim().toUpperCase();
            isVip = cleanCode.startsWith("VIP") && cleanCode.length() >= 8; // >= 8 instead of > 8
            System.out.println(isVip ? "VIP status confirmed: " + cleanCode : "Standard Customer: " + cleanCode);
        }

        int totalUnits = 0;
        double highestItemPrice = 0.0;
        double subtotal = 0.0;

        int itemsToScan = Math.min(itemPrices.length, MAX_CART_ITEMS);

        for (int i = 0; i < itemsToScan; i++) {
            String currentName = productNames[i];
            double currentPrice = itemPrices[i];
            int currentQty = quantity[i];

            if (currentQty <= 0) {
                System.out.println("Skipping Item #" + (i + 1) + " (" + currentName + "): Cancelled or invalid quantity (" + currentQty + ").");
                continue;
            }

            double lineTotal = currentPrice * currentQty;

            if (subtotal + lineTotal > VALUE_LIMIT) {
                System.out.printf("SECURITY ALERT: Adding Item #%d (%s - R%.2f) exceeds the R%.2f limit! Manager approval required.%n",
                        (i + 1), currentName, lineTotal, VALUE_LIMIT);
                break;
            }

            subtotal += lineTotal;
            totalUnits += currentQty;
            highestItemPrice = Math.max(highestItemPrice, currentPrice);

            System.out.printf("Item #%d (%s) added (%d x R%.2f) | Subtotal: R%.2f%n",
                    (i + 1), currentName, currentQty, currentPrice, subtotal);
        }

        System.out.println("\n--- Cart Summary ---");
        System.out.println("Physical Units Scanned: " + totalUnits);
        System.out.printf("Highest Unit Price: R%.2f%n", highestItemPrice);
        System.out.printf("Approved Subtotal: R%.2f%n", subtotal);

        double transactionFee = 0.0;
        boolean isPaymentValid = true;

        switch (paymentMethod) {
            case 1:
                transactionFee = 0.00;
                System.out.println("Payment Method: Cash (Fee: R0.00)");
                break;
            case 2:
                transactionFee = 15.50;
                System.out.println("Payment Method: Card (Fee: R15.50");
                break;
            case 3:
                transactionFee = 5.00;
                System.out.println("Payment Method: EFT (Fee: R5.00");
                break;
            default:
                isPaymentValid = false;
                System.out.println("Warning: invalid payment method code (" + paymentMethod + ")");
                return;

        }

        //boolean isVip = true;
        double grandTotal = 0;
        int loyaltyPointsEarned = 0;
        double vatAmount = 0;
        double averageItemCost = 0;
        if (isPaymentValid) {

            double discountRate = isVip ? 0.10 : 0.0;
            double discountAmount = subtotal * discountRate;
            double discountedSubtotal = subtotal - discountAmount;

            vatAmount = discountedSubtotal * VAT_RATE;
            grandTotal = discountedSubtotal + vatAmount + transactionFee;

            averageItemCost = (totalUnits > 0) ? (discountedSubtotal / (double) totalUnits) : 0.0;

            loyaltyPointsEarned = (int) grandTotal;
        }

        int topCounter = 0;
        while (topCounter < 40) {
            System.out.print("=");
            topCounter++;
        }
        System.out.println();


        System.out.println("          RETAIL CHECKOUT RECEIPT       ");
        System.out.println("Customer ID:          " + cleanCode);
        System.out.println("VIP Status:           " + (isVip ? "Verified VIP" : "Standard"));
        System.out.println("----------------------------------------");

        https://github.com/Leonard-CM/retail-checkout-terminal.git

        System.out.printf("Most Expensive Item:  R%.2f%n", highestItemPrice);
        System.out.printf("Average Item Price:   R%.2f%n", averageItemCost);
        System.out.printf("Tax Amount (15%% VAT): R%.2f%n", vatAmount);
        System.out.println("Loyalty Points:       " + loyaltyPointsEarned + " pts");


        long roundedGrandTotal = Math.round(grandTotal);
        System.out.println("FINAL TOTAL (Rounded): R" + roundedGrandTotal);

        int bottomCounter = 0;
        while (bottomCounter < 40) {
            System.out.print("=");
            bottomCounter++;
        }
        System.out.println();


    }
}