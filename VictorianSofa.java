public class VictorianSofa implements Sofa {
    private static final String STYLE = "Victorian";
    private static final int PRICE = 800;
    private static final int SEATING_CAPACITY = 3;

    @Override
    public void lieOn() {
        System.out.println("Resting gracefully on an ornate Victorian sofa with golden details");
    }

    @Override
    public String getStyle() {
        return STYLE;
    }

    @Override
    public int getPrice() {
        return PRICE;
    }

    @Override
    public int getSeatingCapacity() {
        return SEATING_CAPACITY;
    }

    @Override
    public String toString() {
        return String.format("%s Sofa - %d seats ($%d)", STYLE, SEATING_CAPACITY, PRICE);
    }
}