package product;
public class Food extends Product {
    private String expiryDate;
        public Food(String name, double price, String expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }   
    @Override
    public String getInfo() {
        return String.format("[Thuc pham] %s - Gia: %.2f VND - HSD: %s",name, price, expiryDate);                           
    }   
    public String getExpiryDate() {
        return expiryDate;
    }   
    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
}

