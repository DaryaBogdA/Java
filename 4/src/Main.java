import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Bouquet bouquet = new Bouquet();

        bouquet.addFlower(new Rose(5, LocalDate.of(2025, 10, 6), 5));
        bouquet.addFlower(new Tulip(3, LocalDate.of(2025, 10, 7), 6));
        bouquet.addFlower(new Sunflower(7, LocalDate.of(2025, 10, 5), 9));
        bouquet.addFlower(new Rose(5, LocalDate.of(2025, 10, 9), 2));

        bouquet.addAccesory(new Accessory("Ribbon", 2, "red"));
        bouquet.addAccesory(new Accessory("Bow", 2.5, "white"));

        bouquet.show();
        System.out.println("---------Sort by days--------");
        bouquet.sortByDays();
        bouquet.show();

        double sm;
        System.out.println();
        System.out.println("Enter stem sm");
        sm = scan.nextDouble();
        bouquet.stemChoise(sm);
    }

}

