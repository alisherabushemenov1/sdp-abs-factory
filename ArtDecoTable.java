public class ArtDecoTable implements Table {
    private static final String STYLE = "Art Deco";
    private static final int PRICE = 550;
    private static final String SHAPE = "Octagonal with mirrored surface and chrome legs";

    @Override
    public void putItemsOn() {
        System.out.println("Placing items on a glamorous Art Deco table with stepped geometric base");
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
