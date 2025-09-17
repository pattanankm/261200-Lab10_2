public class XpayToPayDAdapter implements PayD {
    private final Xpay xpay;

    public XpayToPayDAdapter(Xpay xpay) {
        this.xpay = xpay;
    }

    @Override
    public long getCreditCardNo() {
        // Convert String to long
        return Long.parseLong(xpay.getCreditCardNo());
    }

    @Override
    public void setCreditCardNo(long creditCardNo) {
        // Convert long to String
        xpay.setCreditCardNo(String.valueOf(creditCardNo));
    }

    @Override
    public String getCardOwnerName() {
        // Map getCustomerName() to getCardOwnerName()
        return xpay.getCustomerName();
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        // Map setCardOwnerName() to setCustomerName()
        xpay.setCustomerName(cardOwnerName);
    }

    @Override
    public String getCardExpMonthYear() {
        // Combine month and year from separate methods
        return xpay.getCardExpMonth() + "/" + xpay.getCardExpYear();
    }

    @Override
    public void setCardExpMonthYear(String cardExpMonthYear) {
        // Split combined month/year into separate values
        String[] parts = cardExpMonthYear.split("/");
        if (parts.length == 2) {
            xpay.setCardExpMonth(parts[0]);
            xpay.setCardExpYear(parts[1]);
        }
    }

    @Override
    public Integer getCVVNo() {
        // Convert Short to Integer
        return xpay.getCardCVVNo().intValue();
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        // Convert Integer to Short
        xpay.setCardCVVNo(cVVNo.shortValue());
    }

    @Override
    public Double getTotalAmount() {
        // Map getAmount() to getTotalAmount()
        return xpay.getAmount();
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        // Map setTotalAmount() to setAmount()
        xpay.setAmount(totalAmount);
    }
}