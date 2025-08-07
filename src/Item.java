public abstract class Item implements Comparable<Item> {
    private String id;
    private String name;
    private double price;
    private int quantity;
    public Item(){

    }
    public Item(String id, String name, double price, int quantity){
        this.id=id;
        this.name=name;
        this.price=price;
        this.quantity=quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public int compareTo(Item other){
        //ascending Order
        if(this.price<other.price){
            return -1;
        }else if(this.price>other.price){
            return 1;
        }
        return 0;

    }
    public String toString() {
        return name + " (ID: " + id + ", Price: $" + price + ", Quantity: " + quantity + ")";
    }

}
