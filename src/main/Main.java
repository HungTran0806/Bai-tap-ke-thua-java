package main;

import product.Product;
import product.Electronics;
import product.Food;
import product.Clothing;
import order.Order;
import payment.CashPayment;
import payment.CreditCardPayment;
import payment.MomoPayment;
public class Main {
    public static void main(String[] args) {
        System.out.println("|HE THONG QUAN LY CUA HANG BAN LE|");
        System.out.println("THEM SAN PHAM VAO KHO:");
        
        Product laptop = new Electronics("Laptop Dell XPS 15", 25000000, 24);
        Product phone = new Electronics("iPhone 15 Pro", 30000000, 12);
        Product rice = new Food("Gao ST25", 150000, "31/12/2025");
        Product milk = new Food("Sua tuoi Vinamilk", 35000, "15/11/2025");
        Product shirt = new Clothing("Ao so mi nam", 350000, "L");
        Product jeans = new Clothing("Quan jean nu", 450000, "M");
        
        System.out.println(laptop.getInfo());
        System.out.println(phone.getInfo());
        System.out.println(rice.getInfo());
        System.out.println(milk.getInfo());
        System.out.println(shirt.getInfo());
        System.out.println(jeans.getInfo());

        System.out.println("DON HANG #1 - TIEN MAT");                     
        Order order1 = new Order();
        order1.addProduct(laptop);
        order1.addProduct(rice);
        order1.addProduct(shirt);
        order1.setPaymentMethod(new CashPayment());
        order1.checkout();

        System.out.println("DON HANG #2 - THE TIN DUNG");       
        Order order2 = new Order();
        order2.addProduct(phone);
        order2.addProduct(milk);
        order2.setPaymentMethod(new CreditCardPayment("1234567890123456"));
        order2.checkout();

        System.out.println("DON HANG #3 - VI MOMO");        
        Order order3 = new Order();
        order3.addProduct(jeans);
        order3.addProduct(rice);
        order3.addProduct(milk);
        order3.setPaymentMethod(new MomoPayment("0912345678"));
        order3.checkout();

        System.out.println("DON HANG TRONG");        
        Order emptyOrder = new Order();
        emptyOrder.setPaymentMethod(new CashPayment());
        emptyOrder.checkout();

        System.out.println("   TEST: CHUA CHON PHUONG THUC THANH TOAN");        
        Order noPaymentOrder = new Order();
        noPaymentOrder.addProduct(laptop);
        noPaymentOrder.checkout();
    }
}