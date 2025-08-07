import java.util.*;
public class Inventory<T extends Item> {
    private Map<String, T> items;

    public Inventory() {
        items = new HashMap<>();
    }

    public void add(T item) throws InvalidQuantityException, DuplicateItemException {
        if (item.getQuantity() <= 0) {
            throw new InvalidQuantityException("Quantity must be greater than zero.");
        }
        if (items.containsKey(item.getId())) {
            throw new DuplicateItemException("Item with ID '" + item.getId() + "' already exists.");
        }
        items.put(item.getId(), item);
    }

    public void removeItem(String id) {
        items.remove(id);
    }

    public T getItem(String id) {
        return items.get(id);
    }

    public Collection<T> getAllItems() {
        return items.values();
    }

    public void addItem(T item) {
        if (item.getQuantity() <= 0) {
            System.out.println("Error adding item: Quantity must be greater than zero.");
            return;
        }
        if (items.containsKey(item.getId())) {
            System.out.println("Error adding item: Item with ID '" + item.getId() + "' already exists.");
            return;
        }
        items.put(item.getId(), item);
    }

}
