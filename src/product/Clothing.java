package product;
public class Clothing extends Product {
    private String size;
        public Clothing(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }   
    @Override
    public String getInfo() {
        return String.format("[Quan ao] %s - Gia: %.0f VND - Size: %s",name, price, size);                            
    }    
    public String getSize() {
        return size;
    }    
    public void setSize(String size) {
        this.size = size;
    }
}