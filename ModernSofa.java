public class ModernSofa implements Sofa {
    private static final String STYLE = "Modern";
    private static final int PRICE = 600;
    private static final int SEATING_CAPACITY = 2;

    @Override
    public void lieOn() {
        System.out.println("Relaxing on a contemporary modern sofa with clean lines");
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