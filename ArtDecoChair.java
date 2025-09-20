public class ArtDecoChair implements Chair {
    private static final String STYLE = "Art Deco";
    private static final String MATERIAL = "Ebony wood with gold inlays and geometric patterns";
    private static final int PRICE = 420;

    @Override
    public void sitOn() {
        System.out.println("Sitting stylishly on an Art Deco chair with bold geometric lines and luxurious finish");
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
    public String getMaterial() {
        return MATERIAL;
    }

    @Override
    public String toString() {
        return String.format("%s Chair - %s ($%d)", STYLE, MATERIAL, PRICE);
    }
}