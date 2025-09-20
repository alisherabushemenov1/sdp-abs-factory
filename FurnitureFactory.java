public interface FurnitureFactory {
    Chair createChair();
    Sofa createSofa();
    Table createTable();

    /**
     * Convenience method to create a complete furniture set
     * Ensures all products belong to the same family
     */
    default FurnitureSet createCompleteSet() {
        return new FurnitureSet(createChair(), createSofa(), createTable());
    }

    /**
     * Get the style name of this factory's products
     */
    String getStyleName();
}