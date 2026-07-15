package classwork;

import java.util.ArrayList;
import java.util.List;

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class ShoppingCart {
    private List<Product> items = new ArrayList<>();

    public void addProduct(Product product) {
        items.add(product);
    }

    public List<Product> getItems() {
        return items;
    }

    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("john");
        students.add(1, "mary");
        String first = students.get(0);
        System.out.println("first: " + first);
        students.remove(1);
        students.removeIf(name -> name.startsWith("j"));
        System.out.println("after removeif:" + students);
        
        boolean hasMary = students.contains("Mary");
        boolean isEmpty = students.isEmpty();
        System.out.println("isEmpty: " + isEmpty);
        System.out.println("hasMary: " + hasMary);
    }
}
