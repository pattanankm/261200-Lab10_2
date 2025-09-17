public interface PayD {
    long getCreditCardNo();           // Different return type: long vs String
    String getCardOwnerName();        // Different method name: getCardOwnerName vs getCustomerName
    String getCardExpMonthYear();     // Combined month/year vs separate methods
    Integer getCVVNo();               // Different type: Integer vs Short
    Double getTotalAmount();          // Different method name: getTotalAmount vs getAmount

    void setCreditCardNo(long creditCardNo);
    void setCardOwnerName(String cardOwnerName);
    void setCardExpMonthYear(String cardExpMonthYear);
    void setCVVNo(Integer cVVNo);
    void setTotalAmount(Double totalAmount);
}
