import java.util.ArrayList;
import java.util.List;

public class Train extends Transport {
    protected List<Wagon> wagons = new ArrayList<>();
    protected String energy;
    protected int maxSpeed;

    public Train(String energy, int maxSpeed) {
        super(0, 0);
        this.energy = energy;
        this.maxSpeed = maxSpeed;
    }

    public void addWagon(Wagon wagon) {
        wagons.add(wagon);
        capacity += wagon.getPassengers();
        seatsPassengersNow += wagon.getPassengers();
    }

    public List<Wagon> getWagons() {
        return wagons;
    }

    @Override
    public String getType() {
        return "Train";
    }

    @Override
    public String getEnergySource() {
        return energy;
    }

    @Override
    public int getMaxSpeed() {
        return maxSpeed;
    }


    public void showWagons() {
        for (Wagon wagon : wagons) {
            System.out.println(wagon);
        }
    }
}
