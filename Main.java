public class Main {
    public static void main(String[] args) {
        // Create and configure Xpay object
        Xpay xpay = new XpayImpl();
        xpay.setCreditCardNo("4789565874102365");
        xpay.setCustomerName("NongKhaimook Suayjingjing");
        xpay.setCardExpMonth("09");
        xpay.setCardExpYear("25");
        xpay.setCardCVVNo((short) 235);
        xpay.setAmount(2565.23);

        // Use adapter to make Xpay work with PayD interface
        PayD payD = new XpayToPayDAdapter(xpay);

        // Print values using PayD interface methods
        System.out.println("=== Adapter Pattern 030 ===");
        System.out.println("Credit Card Number : " + payD.getCreditCardNo());
        System.out.println("Card Owner Name : " + payD.getCardOwnerName());
        System.out.println("Card Expiry Date : " + payD.getCardExpMonthYear());
        System.out.println("CVV : " + payD.getCVVNo());
        System.out.println("Total Amount : " + payD.getTotalAmount());
        System.out.println("=== End ===");

        // Demonstrate that we can still use the original Xpay interface
        System.out.println("\n=== Original Xpay Interface ===");
        System.out.println("Customer Name (Xpay) : " + xpay.getCustomerName());
        System.out.println("Card Number (Xpay) : " + xpay.getCreditCardNo());
        System.out.println("Exp Month (Xpay) : " + xpay.getCardExpMonth());
        System.out.println("Exp Year (Xpay) : " + xpay.getCardExpYear());
    }
}
//Adapter Pattern ไม่ต้องมี handler หรือ chain เลย เพราะมันเป็น Structural Pattern ไม่ใช่ Behavioral Pattern