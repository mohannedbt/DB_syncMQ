
package gl2.example.shared;

public class Sale {

    private String date;
    private String city;
    private String product;
    private int quantity;
    private double price;

    public Sale() {
    }

    public Sale(String date, String city, String product, int quantity, double price) {
        this.date = date;
        this.city = city;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters & Setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return date + "," + city + "," + product + "," + quantity + "," + price;
    }
}