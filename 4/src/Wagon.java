public class Wagon {
    public enum Type {
        PLATZKART, COUPE, LUXURY, SEAT
    }

    protected Type type;
    protected int passengers;

    public Wagon(Type type, int passengers) {
        this.type = type;
        this.passengers = passengers;
    }

    public Type getType() {
        return type;
    }

    public int getPassengers() {
        return passengers;
    }

    public int getMaxCapacity() {
        return switch (type) {
            case PLATZKART -> 54;
            case COUPE -> 36;
            case LUXURY -> 20;
            case SEAT -> 60;
        };
    }

    @Override
    public String toString() {
        return "Wagon:" + type + " passengers: " + passengers;
    }
}
