public class VictorianTable implements Table {
    private static final String STYLE = "Victorian";
    private static final int PRICE = 450;
    private static final String SHAPE = "Rectangular with curved edges";

    @Override
    public void putItemsOn() {
        System.out.println("Placing items on an elegant Victorian table with intricate woodwork");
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