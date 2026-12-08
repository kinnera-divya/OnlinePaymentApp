import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== ONLINE PAYMENT SYSTEM ===");
        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");

        System.out.print("Choose payment method: ");
        int choice = sc.nextInt();

        System.out.print("Enter amount: ₹");
        double amount = sc.nextDouble();

        PaymentMethod payment = null;

        switch (choice) {
            case 1:
                payment = new UpiPayment("demo@upi");
                break;

            case 2:
                payment = new CardPayment(
                    "Demo User",
                    "**** **** **** 1234"
                );
                break;

            default:
                System.out.println("Invalid payment method");
        }

        if (payment != null) {
            payment.pay(amount);
        }

        sc.close();
    }
}
