package payment;

public class MomoPayment implements PaymentMethod{
    private String phoneNumber;
    public MomoPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }    
    @Override
    public void pay(double amount) {
        System.out.println("THANH TOAN VI MOMO");
        System.out.printf("So tien thanh toan: %.2f VND%n", amount);
        System.out.println("So dien thoai: " + phoneNumber);
        System.out.println("Thanh toan MoMo thanh cong!");
    }    
    public String getPhoneNumber() {
        return phoneNumber;
    }   
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

}
