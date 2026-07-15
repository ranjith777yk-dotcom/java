import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        try (Scanner obj = new Scanner(System.in)) {
            String a = obj.nextLine();
            System.out.println(a);
        }
    }
}
