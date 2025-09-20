public class FurnitureStoreDemo {

    public static void main(String[] args) {
        System.out.println("=== ABSTRACT FACTORY PATTERN DEMONSTRATION ===\n");

        // Demonstrate creating complete furniture families
        demonstrateFurnitureFamilies();

        // Show consistency within families
        demonstrateStyleConsistency();

        // Practical room design scenarios
        demonstrateRoomDesign();

        // Show pattern benefits
        demonstratePatternBenefits();
    }

    /**
     * Basic demonstration of creating furniture families
     */
    private static void demonstrateFurnitureFamilies() {
        System.out.println("1. CREATING FURNITURE FAMILIES:");
        System.out.println("===============================");

        FurnitureFactory victorianFactory = new VictorianFurnitureFactory();
        FurnitureFactory modernFactory = new ModernFurnitureFactory();
        FurnitureFactory artDecoFactory = new ArtDecoFurnitureFactory();

        FurnitureSet victorianSet = victorianFactory.createCompleteSet();
        FurnitureSet modernSet = modernFactory.createCompleteSet();
        FurnitureSet artDecoSet = artDecoFactory.createCompleteSet();

        victorianSet.displaySet();
        modernSet.displaySet();
        artDecoSet.displaySet();
    }

    /**
     * Shows how Abstract Factory ensures style consistency
     */
    private static void demonstrateStyleConsistency() {
        System.out.println("2. STYLE CONSISTENCY DEMONSTRATION:");
        System.out.println("===================================");

        FurnitureFactory[] factories = {
                new VictorianFurnitureFactory(),
                new ModernFurnitureFactory(),
                new ArtDecoFurnitureFactory()
        };

        for (FurnitureFactory factory : factories) {
            System.out.println("Creating " + factory.getStyleName() + " furniture family:");

            Chair chair = factory.createChair();
            Sofa sofa = factory.createSofa();
            Table table = factory.createTable();

            System.out.println("  All pieces are " + chair.getStyle() + " style");
            System.out.println("  Chair: " + chair.getMaterial());
            System.out.println("  Sofa: " + sofa.getSeatingCapacity() + " seats");
            System.out.println("  Table: " + table.getShape());
            System.out.println("  ✓ Perfect style consistency guaranteed!\n");
        }
    }

    /**
     * Practical room design scenarios
     */
    private static void demonstrateRoomDesign() {
        System.out.println("3. ROOM DESIGN SCENARIOS:");
        System.out.println("=========================");

        // Scenario 1: Luxury living room
        designRoom("Victorian", "Luxury Living Room");

        // Scenario 2: Minimalist office
        designRoom("Modern", "Minimalist Office");

        // Scenario 3: Glamorous lounge
        designRoom("Art Deco", "Glamorous Lounge");
    }

    /**
     * Design a room with specific style
     */
    private static void designRoom(String style, String roomType) {
        System.out.println(roomType + " (" + style + " style):");

        FurnitureFactory factory = getFactoryForStyle(style);
        if (factory != null) {
            FurnitureSet set = factory.createCompleteSet();
            set.demonstrateQuality();
            set.useAllFurniture();
        }
    }

    /**
     * Factory selector method
     */
    private static FurnitureFactory getFactoryForStyle(String style) {
        switch (style.toLowerCase()) {
            case "victorian":
                return new VictorianFurnitureFactory();
            case "modern":
                return new ModernFurnitureFactory();
            case "art deco":
                return new ArtDecoFurnitureFactory();
            default:
                return null;
        }
    }

    /**
     * Shows the key benefits of Abstract Factory pattern
     */
    private static void demonstratePatternBenefits() {
        System.out.println("4. ABSTRACT FACTORY PATTERN BENEFITS:");
        System.out.println("=====================================");

        System.out.println("✓ Ensures product family consistency");
        System.out.println("✓ Easy to switch between entire product families");
        System.out.println("✓ Promotes loose coupling with client code");
        System.out.println("✓ Single place to change product families");
        System.out.println("✓ Guarantees products work well together");

        // Compare prices across families
        System.out.println("\nPrice comparison across families:");
        FurnitureFactory victorianFactory = new VictorianFurnitureFactory();
        FurnitureFactory modernFactory = new ModernFurnitureFactory();
        FurnitureFactory artDecoFactory = new ArtDecoFurnitureFactory();

        FurnitureSet victorianSet = victorianFactory.createCompleteSet();
        FurnitureSet modernSet = modernFactory.createCompleteSet();
        FurnitureSet artDecoSet = artDecoFactory.createCompleteSet();

        System.out.printf("Victorian set total: $%d%n",
                victorianSet.getChair().getPrice() + victorianSet.getSofa().getPrice() + victorianSet.getTable().getPrice());
        System.out.printf("Modern set total: $%d%n",
                modernSet.getChair().getPrice() + modernSet.getSofa().getPrice() + modernSet.getTable().getPrice());
        System.out.printf("Art Deco set total: $%d%n",
                artDecoSet.getChair().getPrice() + artDecoSet.getSofa().getPrice() + artDecoSet.getTable().getPrice());
    }
}