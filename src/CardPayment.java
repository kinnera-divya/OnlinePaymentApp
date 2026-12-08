class CardPayment extends PaymentMethod {

    private String cardHolder;
    private String maskedCardNumber;

    CardPayment(String cardHolder, String maskedCardNumber) {
        super("Card");
        this.cardHolder = cardHolder;
        this.maskedCardNumber = maskedCardNumber;
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount");
            return;
        }

        System.out.println("Payment method: " + getMethodName());
        System.out.println("Card holder: " + cardHolder);
        System.out.println("Card number: " + maskedCardNumber);
        System.out.println("Amount: ₹" + amount);
        System.out.println("Demo payment successful");
    }
}
