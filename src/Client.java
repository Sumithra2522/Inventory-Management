import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Client {
    public static void main(String[] args) {
        List<Item> items= new ArrayList<>();
        Clothing tShirt = new Clothing("C1", "T-Shirt", 19.99, 100, "M");
        Book javaBook = new Book("B1", "Java Programming", 159.9 , 1, "John Doe");
        Electronics laptop = new Electronics("E1", "Laptop", 999.99, 5, 24);

        items.add(tShirt);
        items.add(javaBook);
        items.add(laptop);

//        System.out.println(items.get(0).compareTo(items.get(1)));
//        System.out.println();
        Collections.sort(items);
        for(Item item:items){
            System.out.println(item.getName());
        }
        Inventory<Item> inventory = new Inventory<>();
        inventory.addItem(new Electronics("E01", "Laptop", 1200.0, 5, 24));
        inventory.addItem(new Book("B01", "Java Basics", 35.0, 10, "John Doe"));

        System.out.println(inventory.getItem("E01"));
        inventory.removeItem("B01");


    }
}
