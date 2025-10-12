public abstract class Transport {
    protected int seatsPassengersNow;
    protected int capacity;

    public Transport(int capacity, int seatsPassengersNow) {
        this.capacity = capacity;
        this.seatsPassengersNow = seatsPassengersNow;
    }

    public final int getFreeSeats() {
        return capacity - seatsPassengersNow;
    }

    public final int getBusySeats() {
        return capacity - getFreeSeats();
    }

    public abstract String getType();
    public abstract String getEnergySource();
    public abstract int getMaxSpeed();

    @Override
    public String toString() {
        return getType() + ": all seats: " + capacity + ", busy: " + getBusySeats() + ", free: " + getFreeSeats() + ", energy: " + getEnergySource() + ", max speed: " + getMaxSpeed() + " km/h";
    }
}
