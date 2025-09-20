public class ModernTable implements Table {
    private static final String STYLE = "Modern";
    private static final int PRICE = 300;
    private static final String SHAPE = "Round glass top";

    @Override
    public void putItemsOn() {
        System.out.println("Placing items on a sleek modern table with geometric design");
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
    public String getShape() {
        return SHAPE;
    }

    @Override
    public String toString() {
        return String.format("%s Table - %s ($%d)", STYLE, SHAPE, PRICE);
    }
}
