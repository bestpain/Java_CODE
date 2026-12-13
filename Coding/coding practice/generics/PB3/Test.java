package generics.PB3;

public class Test {
    public static void main(String[] args) {
        Item t1 = new Electronics("Samsung mobile",500.00);
        Item t2 = new Electronics("Boat headphone",25.00);
        Electronics t3 = new Electronics("Lenovo laptop",2500.00);
        Electronics t4 = new Electronics("trimmer",40.00);
        Item t5 = new Food("Panner",2.00);
        Item t6 = new Food("Chips",1.00);
        Item t7 = new Clothing("Levis jeans",15.00);
        Item t8 = new Clothing("black shoes",20.00);

        Inventory<Item> itemInventory = new Inventory<>();
        Inventory<Electronics> electronicsInventory = new Inventory<>();
        Inventory<Food> foodInventory = new Inventory<>();
        Inventory<Clothing> clothingInventory = new Inventory<>();

        itemInventory.addItem(t1);
        itemInventory.addItem(t2);
        itemInventory.addItem(t5);
        itemInventory.addItem(t6);
        itemInventory.addItem(t7);
        itemInventory.addItem(t8);
        electronicsInventory.addItem(t3);
        electronicsInventory.addItem(t4);

        System.out.println("-------ITEM----------");
        Inventory.printInventory(itemInventory);
        itemInventory.removeItem(t6);
        System.out.println("-------ELECTRONICS----------");
        Inventory.printInventory(electronicsInventory);

        Inventory.transferItems(electronicsInventory, itemInventory);
        System.out.println("-------ITEM----------");
        Inventory.printInventory(itemInventory);
        System.out.println("-------ELECTRONICS----------");
        Inventory.printInventory(electronicsInventory);

        Inventory<Electronics> e1 = new Inventory<>();
        Inventory<Clothing> c1 = new Inventory<>();

        Inventory<Electronics> e2 = new Inventory<>();
        Inventory.transferItems(e1, itemInventory); // works with <T extends Item>

    }
}
