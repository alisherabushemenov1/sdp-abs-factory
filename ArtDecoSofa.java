public class ArtDecoSofa implements Sofa {
    private static final String STYLE = "Art Deco";
    private static final int PRICE = 950;
    private static final int SEATING_CAPACITY = 3;

    @Override
    public void lieOn() {
        System.out.println("Lounging luxuriously on an Art Deco sofa with sunburst patterns and rich velvet");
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