import java.util.*;

public class AllTransports {
    protected int summaAllCapacity = 0;
    protected int summaFreeSeats = 0;
    protected int summaBusySeats = 0;
    List<Transport> transports = new ArrayList<>();

    public void addTransport(Transport transport){
        transports.add(transport);
    }

    public void allCapacity(){
        for(Transport t : transports){
            summaAllCapacity += t.capacity;
        }
    }

    public void allFreeSeats(){
        for(Transport t : transports){
            summaFreeSeats += t.getFreeSeats();
        }
    }

    public void allBusySeats(){
        for(Transport t : transports){
            summaBusySeats += t.getBusySeats();
        }
    }

    public void show(){
        for(Transport t : transports){
            System.out.println(t.toString());
        }
        System.out.println("All seats: " + summaAllCapacity);
        System.out.println("Free seats: " + summaFreeSeats);
        System.out.println("Busy seats: " + summaBusySeats);
    }
}
