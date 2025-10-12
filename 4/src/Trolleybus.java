public class Trolleybus extends Transport {
    private int seatsPassengersNow;
    protected String energy;
    protected int maxSpeed;

    public Trolleybus(int capacity, int seatsPassengersNow, String energy, int maxSpeed) {
        super(capacity, seatsPassengersNow);
        this.energy = energy;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String getType() {
        return "Trolleybus";
    }

    @Override
    public String getEnergySource() {
        return energy;
    }

    @Override
    public int getMaxSpeed() {
        return maxSpeed;
    }
}

