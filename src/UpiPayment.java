class UpiPayment extends PaymentMethod {

    private String upiId;

    UpiPayment(String upiId) {
        super("UPI");
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount");
            return;
        }

        System.out.println("Payment method: " + getMethodName());
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: ₹" + amount);
        System.out.println("Demo payment successful");
    }
}
