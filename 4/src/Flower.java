import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Flower {
    private String name;
    private double price;
    private LocalDate date;
    private double lengthStem;

    public Flower(String name, double price, LocalDate date, double lengthStem){
        this.name = name;
        this.date = date;
        this.price = price;
        this.lengthStem = lengthStem;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public double getLengthStem() {
        return lengthStem;
    }

    public LocalDate getDate() {
        return date;
    }

     public long days(){
        return ChronoUnit.DAYS.between(date, LocalDate.now());
    }

    @Override
    public String toString(){
        return ("Name: " + name + " Price: " + price + " Date: " + days() + " Lenght stem: " + lengthStem);
    }
}
