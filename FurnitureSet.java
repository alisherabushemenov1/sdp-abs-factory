public class FurnitureSet {
    private final Chair chair;
    private final Sofa sofa;
    private final Table table;

    public FurnitureSet(Chair chair, Sofa sofa, Table table) {
        this.chair = chair;
        this.sofa = sofa;
        this.table = table;
    }

    public void displaySet() {
        System.out.println("=== Complete Furniture Set ===");
        System.out.println("Chair: " + chair);
        System.out.println("Sofa: " + sofa);
        System.out.println("Table: " + table);
        System.out.println("Total Price: $" + getTotalPrice());
        System.out.println("Style: " + chair.getStyle());
        System.out.println("==============================\n");
    }

    public void useAllFurniture() {
        System.out.println("Using the complete " + chair.getStyle() + " furniture set:");
        chair.sitOn();
        sofa.lieOn();
        table.putItemsOn();
        System.out.println("Perfect harmony in " + chair.getStyle() + " style!\n");
    }

    public void demonstrateQuality() {
        System.out.println("Quality demonstration of " + chair.getStyle() + " furniture:");
        System.out.println("All pieces share consistent " + chair.getStyle() + " design language");
        System.out.println("Materials and craftsmanship are perfectly matched");
        System.out.println("Total investment: $" + getTotalPrice() + "\n");
    }

    private int getTotalPrice() {
        return chair.getPrice() + sofa.getPrice() + table.getPrice();
    }

    // Getters
    public Chair getChair() { return chair; }
    public Sofa getSofa() { return sofa; }
    public Table getTable() { return table; }
}