package payment;
public class CreditCardPayment implements PaymentMethod {
    private String cardNumber;
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }   
    @Override
    public void pay(double amount) {
        System.out.println("THANH TOAN THE TIN DUNG");
        System.out.printf("So tien thanh toan: %.2f VND%n", amount);
        System.out.println("So the: **** **** **** " + 
            cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Thanh toan the thanh cong!");

    }   
    public String getCardNumber() {
        return cardNumber;
    }   
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}