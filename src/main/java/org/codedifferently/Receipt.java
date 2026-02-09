package org.codedifferently;

import java.util.Random;

public class Receipt {

    String storeName;
    int visitId;
    double total;

    Random rand = new Random();

    //constructor method
    public Receipt(String storeName, int visitId, double total) {
        this.storeName = storeName;
        this.visitId = visitId;
        this.total = total;
    }

    public double mysteryDiscount() {
        return rand.nextInt(21); // 0–20% discount
    }

    public boolean luckyVisitBonus() {
        return visitId % 5 == 0; // lucky if divisible by 5
    }

    public String vipCoupon() {
        String[] coupons = {
                "VIP10", "SAVE20", "FREEITEM", "BONUS5", "MEGADEAL"
        };
        return coupons[rand.nextInt(coupons.length)];
    }

    public String tagline() {
        String[] lines = {
                "Thanks for shopping like a boss!",
                "Saving money never looked this good!",
                "Come back soon for more deals!",
                "Your wallet says thank you!",
                "Where smart shoppers shop!"
        };
        return lines[rand.nextInt(lines.length)];
    }

    public void printReceipt(double budget) {

        double discount = mysteryDiscount();
        double finalTotal = total - (total * discount / 100);

        System.out.println("\n====== RECEIPT ======");
        System.out.println("Store: " + storeName);
        System.out.println("Visit ID: " + visitId);

        if (luckyVisitBonus()) {
            System.out.println(" Lucky Visit Bonus Activated!");
            finalTotal -= 5;

        }

        System.out.println("Mystery Discount: " + discount + "%");
        System.out.println("VIP Coupon: " + vipCoupon());

        System.out.printf("Final Total: $%.2f\n", finalTotal);

        System.out.print("Rating: ");
        for(int i = 0; i < 5; i++) {
            System.out.print("Star");
        }
        System.out.println();

        if(finalTotal > budget) {
            System.out.println(" can not purchase ");
        } else {
            System.out.println(" Within budget!");
        }

        System.out.println(tagline());
        System.out.println("=====================");


    }
}
