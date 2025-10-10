import java.time.LocalDate;

public class Accessory {
    private String name;
    private double price;
    private String color;

    public Accessory(String name, double price, String color) {
        this.name = name;
        this.price = price;
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString(){
        return "Name: " + name + " Price: " + price + " Color: " + color;
    }
}
