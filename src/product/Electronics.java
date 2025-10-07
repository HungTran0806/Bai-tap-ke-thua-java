package product;
public class Electronics extends Product {
    private int warrantyTime;
    public Electronics(String name, double price, int warrantyTime) {
        super(name, price);
        this.warrantyTime = warrantyTime;
    }    
    @Override
    public String getInfo() {
        return String.format("[Dien tu] %s - Gia: %.0f VND - Bao hanh: %d thang",name, price, warrantyTime);                           
    }   
    public int getWarrantyTime() {
        return warrantyTime;
    }    
    public void setWarrantyTime(int warrantyTime) {
        this.warrantyTime = warrantyTime;
    }
}