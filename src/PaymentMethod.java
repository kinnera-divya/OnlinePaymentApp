abstract class PaymentMethod {

    private String methodName;

    PaymentMethod(String methodName) {
        this.methodName = methodName;
    }

    public String getMethodName() {
        return methodName;
    }

    public abstract void pay(double amount);
}
