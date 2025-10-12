public class Bus extends Transport{
    protected boolean hasWifi;
    private int seatsPassengersNow;
    protected String energy;
    protected int maxSpeed;

    public Bus(int capacity, int seatsPassengersNow, boolean hasWifi, String energy, int maxSpeed) {
        super(capacity, seatsPassengersNow);
        this.hasWifi = hasWifi;
        this.energy = energy;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String getType() {
        return "Bus";
    }

    @Override
    public String getEnergySource() {
        return energy;
    }

    @Override
    public int getMaxSpeed(){
        return maxSpeed;
    }

    public boolean hasWifi() {
        return hasWifi;
    }
}
