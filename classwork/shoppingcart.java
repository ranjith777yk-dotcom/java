import java.util.ArrayList;
import java.util.List;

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
        students.remove(1);
        students.removeIf(name -> name.startsWith("j"));
        System.out.println("after removeif:" + students);
        
        boolean hasMary = students.contains("Mary");
        boolean isEmpty = students.isEmpty();
    }
}
