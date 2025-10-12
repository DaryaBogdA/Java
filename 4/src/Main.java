import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String [] args){
        AllTransports all = new AllTransports();

        Trolleybus trolley = new Trolleybus(35, 20, "Electric", 60);
        Bus bus = new Bus(40, 30, true, "Diesel", 80);

        all.addTransport(bus);
        all.addTransport(trolley);

        Train train = new Train("Electric", 120);
        train.addWagon(new Wagon(Wagon.Type.PLATZKART, 50));
        train.addWagon(new Wagon(Wagon.Type.COUPE, 30));
        train.addWagon(new Wagon(Wagon.Type.LUXURY, 10));
        all.addTransport(train);

        all.allCapacity();
        all.allFreeSeats();
        all.allBusySeats();

        System.out.println("-----------------------All transports-----------------------");
        all.show();
        System.out.println();
        System.out.println("-----------------------Wagons by train-----------------------");
        train.showWagons();
    }

    public static void main_2() {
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

