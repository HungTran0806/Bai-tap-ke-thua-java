package order;
import product.Product;
import payment.PaymentMethod;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products;
    private PaymentMethod paymentMethod;
    public Order() {
        this.products = new ArrayList<>();
    }
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Da them: " + product.getInfo());
    }
    public double getTotalAmount() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }
    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    public void showOrderDetails() {
        System.out.println("|CHI TIET DON HANG|");
        
        if (products.isEmpty()) {
            System.out.println("Don hang trong!");
            return;
        }
        
        int index = 1;
        for (Product product : products) {
            System.out.printf("%d. %s%n", index++, product.getInfo());
        }
        System.out.printf("TONG TIEN: %.2f VND%n", getTotalAmount());
    }
    public void checkout() {
        if (products.isEmpty()) {
            System.out.println("Khong the thanh toan! Don hang trong.");
            return;
        }        
        if (paymentMethod == null) {
            System.out.println("Chua chon phuong thuc thanh toan!");
            return;
        }
        
        System.out.println("\nBAT DAU THANH TOAN DON HANG...\n");
        showOrderDetails();
        paymentMethod.pay(getTotalAmount());
        System.out.println("DON HANG DA HOAN TAT! Cam on quy khach!\n");
    }    
    public List<Product> getProducts() {
        return products;
    }    
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
}
