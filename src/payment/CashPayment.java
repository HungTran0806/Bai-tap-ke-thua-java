package payment;

public class CashPayment implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println(" THANH TOAN TIEN MAT ");
        System.out.printf("So tien thanh toan: %.0f VND%n", amount);
        System.out.println("Thanh toan thanh cong!");
    }
}
